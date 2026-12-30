package com.appointmentbooking.controllers;

import com.appointmentbooking.models.Service;

import javax.swing.SwingWorker;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;

/** Re-reads a service before it can be booked. Call from the EDT. */
public class ServiceDetailsController {

    public interface View {
        void showChecking();

        void showDetails(Service service);

        void showUnavailable();

        void showLoadError();
    }

    private static final Logger LOG =
            Logger.getLogger(ServiceDetailsController.class.getName());

    private final View view;
    private final Callable<Optional<Service>> loader;
    private SwingWorker<Optional<Service>, Void> currentLoad;

    public ServiceDetailsController(View view, Callable<Optional<Service>> loader) {
        this.view = Objects.requireNonNull(view);
        this.loader = Objects.requireNonNull(loader);
    }

    public void load() {
        cancel();
        view.showChecking();
        currentLoad = new SwingWorker<>() {
            @Override
            protected Optional<Service> doInBackground() throws Exception {
                return loader.call();
            }

            @Override
            protected void done() {
                if (this != currentLoad || isCancelled()) {
                    return;
                }
                try {
                    get().ifPresentOrElse(view::showDetails, view::showUnavailable);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    LOG.log(Level.WARNING, "Interrupted while loading service details", e);
                    view.showLoadError();
                } catch (ExecutionException e) {
                    LOG.log(Level.SEVERE, "Could not load service details", e.getCause());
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
