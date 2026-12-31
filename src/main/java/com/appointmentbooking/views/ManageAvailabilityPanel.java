
package com.appointmentbooking.views;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;

public class ManageAvailabilityPanel extends JPanel {

    private JTextField dateField;
    private JTextField startTimeField;
    private JTextField endTimeField;
    private JComboBox<String> statusBox;

    private JTable availabilityTable;
    private DefaultTableModel tableModel;

    public ManageAvailabilityPanel() {

        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(245, 248, 245));

        JLabel title = new JLabel("Manage Service Availability");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(new Color(25, 100, 60));

        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        titlePanel.setBackground(new Color(245, 248, 245));
        titlePanel.add(title);

        add(titlePanel, BorderLayout.NORTH);

        // Input form
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        formPanel.setBorder(
            BorderFactory.createTitledBorder("Availability Details")
        );

        dateField = new JTextField(LocalDate.now().toString());
        startTimeField = new JTextField("09:00");
        endTimeField = new JTextField("17:00");

        statusBox = new JComboBox<>(
            new String[]{"Available", "Unavailable"}
        );

        formPanel.add(new JLabel("Date (YYYY-MM-DD):"));
        formPanel.add(dateField);

        formPanel.add(new JLabel("Start Time (HH:MM):"));
        formPanel.add(startTimeField);

        formPanel.add(new JLabel("End Time (HH:MM):"));
        formPanel.add(endTimeField);

        formPanel.add(new JLabel("Status:"));
        formPanel.add(statusBox);

        JButton addButton = new JButton("Add Availability");
        JButton clearButton = new JButton("Clear Fields");

        formPanel.add(addButton);
        formPanel.add(clearButton);

        add(formPanel, BorderLayout.CENTER);

        // Availability table
        tableModel = new DefaultTableModel(
            new String[]{
                "Date", "Start Time", "End Time", "Status"
            }, 0
        );

        availabilityTable = new JTable(tableModel);

        JScrollPane scrollPane =
            new JScrollPane(availabilityTable);

        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(
            BorderFactory.createTitledBorder("Availability Schedule")
        );

        tablePanel.add(scrollPane, BorderLayout.CENTER);

        add(tablePanel, BorderLayout.SOUTH);

        // Add availability
        addButton.addActionListener(e -> addAvailability());

        // Clear fields
        clearButton.addActionListener(e -> clearFields());
    }

    private void addAvailability() {

        try {
            LocalDate date =
                LocalDate.parse(dateField.getText().trim());

            LocalTime start =
                LocalTime.parse(startTimeField.getText().trim());

            LocalTime end =
                LocalTime.parse(endTimeField.getText().trim());

            if (!end.isAfter(start)) {
                JOptionPane.showMessageDialog(
                    this,
                    "End time must be after start time."
                );
                return;
            }

            String status =
                statusBox.getSelectedItem().toString();

            tableModel.addRow(new Object[]{
                date,
                start,
                end,
                status
            });

            JOptionPane.showMessageDialog(
                this,
                "Availability added successfully!"
            );

            clearFields();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                this,
                "Please enter valid date and time values."
            );
        }
    }

    private void clearFields() {
        dateField.setText(LocalDate.now().toString());
        startTimeField.setText("09:00");
        endTimeField.setText("17:00");
        statusBox.setSelectedIndex(0);
    }
}
