package Views;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class AppointmentRequestPanel extends JPanel {

    private JTable table;
    private DefaultTableModel model;
    private JButton approveBtn, rejectBtn, refreshBtn;
    private int adminId = 1;

    public AppointmentRequestPanel() {
        setLayout(new BorderLayout());

        JLabel title = new JLabel("El's Beauty Lounge - Pending Requests", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        add(title, BorderLayout.NORTH);

        String[] columns = {"ID", "Customer", "Service", "Staff", "Price (MK)", "Date", "Time", "Status"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        approveBtn = new JButton("Approve");
        rejectBtn = new JButton("Reject");
        refreshBtn = new JButton("Refresh");
        bottom.add(approveBtn);
        bottom.add(rejectBtn);
        bottom.add(refreshBtn);
        add(bottom, BorderLayout.SOUTH);

        approveBtn.addActionListener(e -> changeStatus("APPROVED"));
        rejectBtn.addActionListener(e -> changeStatus("REJECTED"));
        refreshBtn.addActionListener(e -> loadDummyData());

        loadDummyData();
    }

    private void loadDummyData() {
        model.setRowCount(0);
        // El's Beauty Lounge - dummy data until DB is connected
        model.addRow(new Object[]{1, "Chisomo K.", "Acrylic Nails", "Hazel", "30,000", "2026-12-30", "10:00", "PENDING"});
        model.addRow(new Object[]{2, "Vanessa M.", "Classic Lashes", "Thoko", "25,000", "2026-12-30", "11:30", "PENDING"});
        model.addRow(new Object[]{3, "Grace N.", "Gel Nails", "Tammah", "20,000", "2026-12-30", "13:00", "PENDING"});
        model.addRow(new Object[]{4, "Tawina P.", "Volume Lashes", "Trinity", "45,000", "2026-12-31", "09:00", "PENDING"});
        model.addRow(new Object[]{5, "Mphatso L.", "Manicure + Pedicure", "Hazel", "15,000", "2026-12-31", "14:00", "PENDING"});
    }

    private void changeStatus(String newStatus) {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a request first!");
            return;
        }
        int id = (int) model.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to " + newStatus + " request #" + id + "?",
            "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            model.setValueAt(newStatus, row, 7);
            JOptionPane.showMessageDialog(this, "Request #" + id + " " + newStatus);
        }
    }
}