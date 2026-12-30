package com.appointmentbooking;

import com.appointmentbooking.models.Service;
import com.appointmentbooking.views.CustomerDashboard;

import javax.swing.SwingUtilities;
import java.math.BigDecimal;
import java.util.List;

/** Runs the customer dashboard with sample data, without a database. */
public final class DashboardPreview {

    private DashboardPreview() {
    }

    public static void main(String[] args) {
        List<Service> samples = List.of(
                sample("Classic Haircut", "Grace Cuts Salon",
                        "Men/women precision cut and styling.", "5000.00", 30),
                sample("Full Car Servicing", "Phiri Auto Garage",
                        "Oil change, filter check & diagnostics.", "65000.00", 90));
        SwingUtilities.invokeLater(() ->
                new CustomerDashboard("Chisomo", () -> samples, null).setVisible(true));
    }

    private static Service sample(String name, String provider, String description,
                                  String price, int minutes) {
        Service service = new Service(
                1, name, description, new BigDecimal(price), minutes);
        service.setProviderName(provider);
        return service;
    }
}
