package Views;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class AppointmentHistoryPanel extends JPanel {

    private JTable table;
    private DefaultTableModel model;
    private JComboBox<String> filterBox;

    public AppointmentHistoryPanel() {
        setLayout(new BorderLayout());

        JLabel title = new JLabel("El's Beauty Lounge - Appointment History", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        add(title, BorderLayout.NORTH);

        JPanel top = new JPanel();
        top.add(new JLabel("Filter by Status:"));
        filterBox = new JComboBox<>(new String[]{"All", "PENDING", "APPROVED", "REJECTED"});
        top.add(filterBox);
        JButton filterBtn = new JButton("Filter");
        top.add(filterBtn);
        add(top, BorderLayout.SOUTH);

        String[] columns = {"ID", "Customer", "Service", "Staff", "Price (MK)", "Date", "Time", "Status"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        filterBtn.addActionListener(e -> loadDummyData());
        loadDummyData();
    }

    private void loadDummyData() {
        model.setRowCount(0);
        String filter = (String) filterBox.getSelectedItem();
        // El's Beauty Lounge - Past + Upcoming
        addIf(filter, new Object[]{1, "Chisomo K.", "Acrylic Nails", "Hazel", "30,000", "2026-12-28", "10:00", "APPROVED"});
        addIf(filter, new Object[]{2, "Vanessa M.", "Classic Lashes", "Thoko", "25,000", "2026-12-29", "11:30", "APPROVED"});
        addIf(filter, new Object[]{3, "Grace N.", "Gel Nails", "Tammah", "20,000", "2026-12-29", "13:00", "REJECTED"});
        addIf(filter, new Object[]{4, "Tawina P.", "Volume Lashes", "Trinity", "45,000", "2026-12-30", "09:00", "PENDING"});
        addIf(filter, new Object[]{5, "Mphatso L.", "Manicure + Pedicure", "Hazel", "15,000", "2026-12-31", "14:00", "PENDING"});
    }

    private void addIf(String filter, Object[] row) {
        if (filter.equals("All") || filter.equals(row[7])) {
            model.addRow(row);
        }
    }
}