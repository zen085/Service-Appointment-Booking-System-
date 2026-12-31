
package com.appointmentbooking.views;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ManageServicesPanel extends JPanel {

    private JTextField nameField;
    private JTextField descriptionField;
    private JTextField priceField;
    private JTextField durationField;

    private JTable serviceTable;
    private DefaultTableModel tableModel;

    public ManageServicesPanel() {

        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(245, 248, 245));

        JLabel title = new JLabel("Manage Services");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(new Color(0, 100, 55));

        add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(
            new GridLayout(5, 2, 10, 10)
        );

        form.setBorder(
            BorderFactory.createTitledBorder("Service Details")
        );

        nameField = new JTextField();
        descriptionField = new JTextField();
        priceField = new JTextField();
        durationField = new JTextField();

        form.add(new JLabel("Service Name:"));
        form.add(nameField);

        form.add(new JLabel("Description:"));
        form.add(descriptionField);

        form.add(new JLabel("Price (MWK):"));
        form.add(priceField);

        form.add(new JLabel("Duration (Minutes):"));
        form.add(durationField);

        JButton addButton = new JButton("Add Service");
        JButton clearButton = new JButton("Clear");

        form.add(addButton);
        form.add(clearButton);

        tableModel = new DefaultTableModel(
            new String[]{
                "Name", "Description",
                "Price (MWK)", "Duration"
            }, 0
        );

        serviceTable = new JTable(tableModel);

        add(form, BorderLayout.CENTER);
        add(new JScrollPane(serviceTable), BorderLayout.SOUTH);

        addButton.addActionListener(e -> addService());
        clearButton.addActionListener(e -> clearFields());
    }

    private void addService() {

        try {
            String name = nameField.getText().trim();
            String description =
                descriptionField.getText().trim();

            double price =
                Double.parseDouble(priceField.getText());

            int duration =
                Integer.parseInt(durationField.getText());

            if (name.isEmpty() || price < 0 || duration <= 0) {
                throw new IllegalArgumentException();
            }

            tableModel.addRow(new Object[]{
                name, description, price, duration
            });

            clearFields();

            JOptionPane.showMessageDialog(
                this, "Service added to the table."
            );

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                this, "Enter valid price and duration."
            );
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(
                this, "Check the service name, price and duration."
            );
        }
    }

    private void clearFields() {
        nameField.setText("");
        descriptionField.setText("");
        priceField.setText("");
        durationField.setText("");
    }
}
