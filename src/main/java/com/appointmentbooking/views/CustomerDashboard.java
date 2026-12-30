package com.appointmentbooking.views;

import com.appointmentbooking.controllers.CustomerDashboardController;
import com.appointmentbooking.dao.ServiceDAO;
import com.appointmentbooking.models.Service;
import com.appointmentbooking.models.User;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.Scrollable;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Rectangle;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.Callable;
import java.util.function.Consumer;

/** Customer home window. Create it on the Event Dispatch Thread. */
public class CustomerDashboard extends JFrame implements CustomerDashboardController.View {

    private static final int GAP = 16;

    private final CustomerDashboardController controller;
    private final Consumer<Service> onSelect;
    private final JPanel cards = new JPanel(new GridLayout(0, 3, GAP, GAP));
    private final JLabel status = ServiceCard.label(
            " ", Font.PLAIN, 13f, ServiceCard.MUTED);
    private final JButton refresh = new JButton("Refresh");

    public CustomerDashboard(User currentUser) {
        this(Objects.requireNonNull(currentUser).getFullname(),
                new ServiceDAO()::getAllActiveServices, CustomerDashboard::openDetails);
    }

    /** For previews and tests. */
    public CustomerDashboard(String customerName, Callable<List<Service>> serviceLoader,
                             Consumer<Service> onSelect) {
        super("Service Appointment Booking");
        this.onSelect = Objects.requireNonNull(onSelect, "onSelect");
        this.controller = new CustomerDashboardController(this, serviceLoader);

        JLabel welcome = ServiceCard.label(
                "Welcome, " + customerName, Font.BOLD, 20f, ServiceCard.INK);
        welcome.setBorder(BorderFactory.createEmptyBorder(GAP, GAP, GAP, GAP));

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Browse Services", createBrowseTab());
        tabs.addTab("My Bookings",
                new JLabel("Booking history is not available yet.", SwingConstants.CENTER));

        add(welcome, BorderLayout.NORTH);
        add(tabs, BorderLayout.CENTER);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(360, 420));
        setSize(900, 620);
        setLocationRelativeTo(null);

        controller.loadServices();
    }

    private JPanel createBrowseTab() {
        refresh.addActionListener(e -> controller.loadServices());

        JPanel toolbar = new JPanel(new BorderLayout());
        toolbar.setBorder(BorderFactory.createEmptyBorder(8, GAP, 8, GAP));
        toolbar.add(status, BorderLayout.WEST);
        toolbar.add(refresh, BorderLayout.EAST);

        cards.setBorder(BorderFactory.createEmptyBorder(GAP, GAP, GAP, GAP));
        JScrollPane scroll = new JScrollPane(new WidthTrackingPanel(cards));
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.getViewport().addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                updateColumns(scroll.getViewport().getWidth());
            }
        });

        JPanel tab = new JPanel(new BorderLayout());
        tab.add(toolbar, BorderLayout.NORTH);
        tab.add(scroll, BorderLayout.CENTER);
        return tab;
    }

    private void updateColumns(int width) {
        int columns = Math.max(1, (width - GAP) / (ServiceCard.CARD_WIDTH + GAP));
        ((GridLayout) cards.getLayout()).setColumns(columns);
        cards.revalidate();
    }

    @Override
    public void showLoading() {
        refresh.setEnabled(false);
        replaceCards(List.of());
        status.setText("Loading services...");
    }

    @Override
    public void showServices(List<Service> services) {
        refresh.setEnabled(true);
        replaceCards(services);
        status.setText(services.isEmpty()
                ? "No services are available yet. Select Refresh to check again."
                : "Services available: " + services.size());
    }

    @Override
    public void showLoadError() {
        refresh.setEnabled(true);
        replaceCards(List.of());
        status.setText("Services could not be loaded. Select Refresh to try again.");
    }

    private void replaceCards(List<Service> services) {
        cards.removeAll();
        services.forEach(service -> cards.add(new ServiceCard(service, onSelect)));
        cards.revalidate();
        cards.repaint();
    }

    private static void openDetails(Service selected) {
        ServiceDAO dao = new ServiceDAO();
        new ServiceDetailsFrame(selected,
                () -> dao.getActiveServiceById(selected.getServiceId()),
                latest -> JOptionPane.showMessageDialog(
                        null, "Booking is not available yet.")
        ).setVisible(true);
    }

    @Override
    public void dispose() {
        controller.cancel();
        super.dispose();
    }

    /** Fits the window's width and scrolls only vertically. */
    private static final class WidthTrackingPanel extends JPanel implements Scrollable {
        WidthTrackingPanel(javax.swing.JComponent content) {
            super(new BorderLayout());
            add(content, BorderLayout.NORTH);
        }

        @Override
        public Dimension getPreferredScrollableViewportSize() {
            return getPreferredSize();
        }

        @Override
        public int getScrollableUnitIncrement(Rectangle visible, int orientation, int direction) {
            return 16;
        }

        @Override
        public int getScrollableBlockIncrement(Rectangle visible, int orientation, int direction) {
            return visible.height;
        }

        @Override
        public boolean getScrollableTracksViewportWidth() {
            return true;
        }

        @Override
        public boolean getScrollableTracksViewportHeight() {
            return false;
        }
    }
}
