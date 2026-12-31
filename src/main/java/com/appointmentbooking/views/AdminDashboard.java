package com.appointmentbooking.views;

import javax.swing.*;
import java.awt.*;

public class AdminDashboard extends JFrame {

    private final int adminId;

    public AdminDashboard(int adminId) {

        this.adminId = adminId;

        setTitle("Service Appointment Booking System");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(20, 83, 45));
        header.setBorder(
            BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );

        JLabel title = new JLabel("ADMIN DASHBOARD");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(Color.WHITE);

        JLabel admin = new JLabel("Admin ID: " + adminId);
        admin.setForeground(Color.WHITE);

        header.add(title, BorderLayout.WEST);
        header.add(admin, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        // Dashboard tabs
        JTabbedPane tabs = new JTabbedPane();

        tabs.addTab(
            "Manage Services",
            new ManageServicesPanel(adminId)
        );

        tabs.addTab(
            "Manage Availability",
            new ManageAvailabilityPanel(adminId)
        );

        // Member 5's panels will be added during integration.

        add(tabs, BorderLayout.CENTER);

        // Footer
        JLabel footer = new JLabel(
            "Service Appointment Booking System",
            SwingConstants.CENTER
        );

        footer.setForeground(Color.WHITE);
        footer.setOpaque(true);
        footer.setBackground(new Color(20, 83, 45));

        add(footer, BorderLayout.SOUTH);
    }
}
