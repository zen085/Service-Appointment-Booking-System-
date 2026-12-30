package com.appointmentbooking.views;

import com.appointmentbooking.controllers.ServiceDetailsController;
import com.appointmentbooking.models.Service;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Insets;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.Callable;
import java.util.function.Consumer;

/** Full details of one service. Create it on the Event Dispatch Thread. */
public class ServiceDetailsFrame extends JFrame implements ServiceDetailsController.View {

    private final ServiceDetailsController controller;
    private final Consumer<Service> onBook;
    private Service service;

    private final JLabel name = ServiceCard.label(
            " ", Font.BOLD, 22f, ServiceCard.INK);
    private final JLabel provider = ServiceCard.label(
            " ", Font.PLAIN, 14f, ServiceCard.MUTED);
    private final JLabel price = ServiceCard.label(
            " ", Font.BOLD, 18f, ServiceCard.ACCENT);
    private final JLabel duration = ServiceCard.label(
            " ", Font.PLAIN, 14f, ServiceCard.MUTED);
    private final JLabel status = ServiceCard.label(
            " ", Font.PLAIN, 13f, ServiceCard.MUTED);
    private final JTextArea description = new JTextArea();
    private final JButton retry = new JButton("Try again");
    private final JButton book = new JButton("Book Appointment");

    /**
     * @param selected the service shown on the clicked card
     * @param loader re-reads that service; empty means no longer offered
     * @param onBook opens booking with the freshly read service
     */
    public ServiceDetailsFrame(Service selected, Callable<Optional<Service>> loader,
                               Consumer<Service> onBook) {
        super("Service details");
        this.service = Objects.requireNonNull(selected);
        this.onBook = Objects.requireNonNull(onBook);
        this.controller = new ServiceDetailsController(this, loader);

        buildLayout();
        fill(selected);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setMinimumSize(new Dimension(360, 360));
        setSize(480, 440);
        setLocationByPlatform(true);

        controller.load();
    }

    private void buildLayout() {
        JPanel heading = new JPanel(new GridLayout(2, 1, 0, 4));
        heading.add(name);
        heading.add(provider);

        description.setEditable(false);
        description.setLineWrap(true);
        description.setWrapStyleWord(true);
        description.setMargin(new Insets(10, 10, 10, 10));
        description.getAccessibleContext().setAccessibleName("Service description");

        JPanel facts = new JPanel(new BorderLayout());
        facts.add(price, BorderLayout.WEST);
        facts.add(duration, BorderLayout.EAST);

        JButton close = new JButton("Close");
        close.addActionListener(e -> dispose());
        retry.addActionListener(e -> controller.load());
        book.addActionListener(e -> {
            book.setEnabled(false);
            onBook.accept(service);
            dispose();
        });

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        buttons.add(close);
        buttons.add(retry);
        buttons.add(book);

        JPanel footer = new JPanel(new GridLayout(3, 1, 0, 8));
        footer.add(facts);
        footer.add(status);
        footer.add(buttons);

        JPanel content = new JPanel(new BorderLayout(0, 14));
        content.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        content.add(heading, BorderLayout.NORTH);
        content.add(new JScrollPane(description), BorderLayout.CENTER);
        content.add(footer, BorderLayout.SOUTH);
        setContentPane(content);
    }

    private void fill(Service service) {
        name.setText(service.getServiceName());
        provider.setText("Provided by " + service.getProviderName());
        String text = service.getDescription();
        description.setText(text == null || text.isBlank()
                ? "No description provided."
                : text);
        description.setCaretPosition(0);
        price.setText(ServiceCard.formatPrice(service.getPrice()));
        duration.setText("Duration: " + service.getDurationMin() + " min");
    }

    @Override
    public void showChecking() {
        setState("Checking latest details...", false, false);
    }

    @Override
    public void showDetails(Service latest) {
        service = latest;
        fill(latest);
        setState(" ", true, false);
    }

    @Override
    public void showUnavailable() {
        setState("This service is no longer available.", false, false);
    }

    @Override
    public void showLoadError() {
        setState("Latest details could not be loaded.", false, true);
    }

    private void setState(String message, boolean canBook, boolean canRetry) {
        status.setText(message);
        book.setEnabled(canBook);
        retry.setVisible(canRetry);
    }

    @Override
    public void dispose() {
        controller.cancel();
        super.dispose();
    }
}
