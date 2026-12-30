package com.appointmentbooking.controllers;

import com.appointmentbooking.models.Service;
import org.junit.jupiter.api.Test;

import javax.swing.SwingUtilities;
import java.math.BigDecimal;
import java.util.Optional;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ServiceDetailsControllerTest {

    @Test
    void showsFreshServiceDetailsOnEventDispatchThread() throws Exception {
        Service service = new Service(
                1, "Classic Haircut", "Cut and styling.", new BigDecimal("5000.00"), 30);
        CountDownLatch loaded = new CountDownLatch(1);
        AtomicReference<Service> displayedService = new AtomicReference<>();
        AtomicBoolean viewUpdatedOnEdt = new AtomicBoolean();

        ServiceDetailsController controller = new ServiceDetailsController(
                new ServiceDetailsController.View() {
                    @Override
                    public void showChecking() {
                        assertTrue(SwingUtilities.isEventDispatchThread());
                    }

                    @Override
                    public void showDetails(Service latest) {
                        viewUpdatedOnEdt.set(SwingUtilities.isEventDispatchThread());
                        displayedService.set(latest);
                        loaded.countDown();
                    }

                    @Override
                    public void showUnavailable() {
                        loaded.countDown();
                    }

                    @Override
                    public void showLoadError() {
                        loaded.countDown();
                    }
                },
                () -> Optional.of(service));

        SwingUtilities.invokeAndWait(controller::load);

        assertTrue(loaded.await(5, TimeUnit.SECONDS), "Service load did not finish");
        assertEquals(service, displayedService.get());
        assertTrue(viewUpdatedOnEdt.get(), "Details must be shown on the EDT");
    }

    @Test
    void showsUnavailableWhenServiceIsNoLongerActive() throws Exception {
        CountDownLatch completed = new CountDownLatch(1);
        AtomicBoolean showedUnavailable = new AtomicBoolean();

        ServiceDetailsController controller = new ServiceDetailsController(
                new ServiceDetailsController.View() {
                    @Override
                    public void showChecking() {
                    }

                    @Override
                    public void showDetails(Service service) {
                        completed.countDown();
                    }

                    @Override
                    public void showUnavailable() {
                        showedUnavailable.set(true);
                        completed.countDown();
                    }

                    @Override
                    public void showLoadError() {
                        completed.countDown();
                    }
                },
                Optional::<Service>empty);

        SwingUtilities.invokeAndWait(controller::load);

        assertTrue(completed.await(5, TimeUnit.SECONDS), "Service load did not finish");
        assertTrue(showedUnavailable.get());
    }

    @Test
    void showsLoadErrorWhenServiceDetailsCannotBeRead() throws Exception {
        CountDownLatch completed = new CountDownLatch(1);
        AtomicBoolean showedError = new AtomicBoolean();

        ServiceDetailsController controller = new ServiceDetailsController(
                new ServiceDetailsController.View() {
                    @Override
                    public void showChecking() {
                    }

                    @Override
                    public void showDetails(Service service) {
                        completed.countDown();
                    }

                    @Override
                    public void showUnavailable() {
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

        SwingUtilities.invokeAndWait(controller::load);

        assertTrue(completed.await(5, TimeUnit.SECONDS), "Service load did not finish");
        assertTrue(showedError.get());
    }
}
