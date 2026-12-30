package com.appointmentbooking.controllers;

import com.appointmentbooking.models.Service;
import org.junit.jupiter.api.Test;

import javax.swing.SwingUtilities;
import java.math.BigDecimal;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CustomerDashboardControllerTest {

    @Test
    void loadsServicesInBackgroundAndPublishesThemOnEventDispatchThread() throws Exception {
        Service service = new Service(
                1, "Classic Haircut", "Cut and styling.", new BigDecimal("5000.00"), 30);
        List<Service> expectedServices = List.of(service);
        CountDownLatch loaded = new CountDownLatch(1);
        AtomicReference<List<Service>> displayedServices = new AtomicReference<>();
        AtomicBoolean loaderRanOnEdt = new AtomicBoolean(true);
        AtomicBoolean viewUpdatedOnEdt = new AtomicBoolean();

        CustomerDashboardController controller = new CustomerDashboardController(
                new CustomerDashboardController.View() {
                    @Override
                    public void showLoading() {
                        assertTrue(SwingUtilities.isEventDispatchThread());
                    }

                    @Override
                    public void showServices(List<Service> services) {
                        viewUpdatedOnEdt.set(SwingUtilities.isEventDispatchThread());
                        displayedServices.set(services);
                        loaded.countDown();
                    }

                    @Override
                    public void showLoadError() {
                        loaded.countDown();
                    }
                },
                () -> {
                    loaderRanOnEdt.set(SwingUtilities.isEventDispatchThread());
                    return expectedServices;
                });

        SwingUtilities.invokeAndWait(controller::loadServices);

        assertTrue(loaded.await(5, TimeUnit.SECONDS), "Service load did not finish");
        assertEquals(expectedServices, displayedServices.get());
        assertTrue(!loaderRanOnEdt.get(), "Database loader must not run on the EDT");
        assertTrue(viewUpdatedOnEdt.get(), "Dashboard updates must run on the EDT");
    }

    @Test
    void showsLoadErrorWhenServiceLoaderFails() throws Exception {
        CountDownLatch completed = new CountDownLatch(1);
        AtomicBoolean showedError = new AtomicBoolean();

        CustomerDashboardController controller = new CustomerDashboardController(
                new CustomerDashboardController.View() {
                    @Override
                    public void showLoading() {
                    }

                    @Override
                    public void showServices(List<Service> services) {
                        completed.countDown();
                    }

                    @Override
                    public void showLoadError() {
                        showedError.set(true);
                        completed.countDown();
                    }
                },
                () -> {
                    throw new IllegalStateException("Database unavailable");
                });

        SwingUtilities.invokeAndWait(controller::loadServices);

        assertTrue(completed.await(5, TimeUnit.SECONDS), "Service load did not finish");
        assertTrue(showedError.get());
    }
}
