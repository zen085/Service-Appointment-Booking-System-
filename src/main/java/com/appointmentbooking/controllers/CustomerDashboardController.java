package com.appointmentbooking.controllers;

import com.appointmentbooking.models.Service;

import javax.swing.SwingWorker;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;

/** Loads dashboard data off the Event Dispatch Thread. Call from the EDT. */
public class CustomerDashboardController {

    public interface View {
        void showLoading();

        void showServices(List<Service> services);

        void showLoadError();
    }

    private static final Logger LOG =
            Logger.getLogger(CustomerDashboardController.class.getName());

    private final View view;
    private final Callable<List<Service>> serviceLoader;
    private SwingWorker<List<Service>, Void> currentLoad;

    public CustomerDashboardController(View view, Callable<List<Service>> serviceLoader) {
        this.view = Objects.requireNonNull(view);
        this.serviceLoader = Objects.requireNonNull(serviceLoader);
    }

    public void loadServices() {
        cancel();
        view.showLoading();
        currentLoad = new SwingWorker<>() {
            @Override
            protected List<Service> doInBackground() throws Exception {
                return serviceLoader.call();
            }

            @Override
            protected void done() {
                if (this != currentLoad || isCancelled()) {
                    return;
                }
                try {
                    view.showServices(get());
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    LOG.log(Level.WARNING, "Interrupted while loading services", e);
                    view.showLoadError();
                } catch (ExecutionException e) {
                    LOG.log(Level.SEVERE, "Could not load services", e.getCause());
                    view.showLoadError();
                } catch (CancellationException e) {
                    // A cancelled or superseded request must not update the view.
                }
            }
        };
        currentLoad.execute();
    }

    public void cancel() {
        if (currentLoad != null) {
            currentLoad.cancel(true);
        }
    }
}
