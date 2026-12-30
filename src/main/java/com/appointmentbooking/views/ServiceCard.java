package com.appointmentbooking.views;

import com.appointmentbooking.models.Service;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.Objects;
import java.util.function.Consumer;

/** Shows one service. It loads nothing and only reports the click. */
public class ServiceCard extends JPanel {

    static final int CARD_WIDTH = 260;
    static final Color INK = new Color(0x1F2A37);
    static final Color MUTED = new Color(0x5B6675);
    static final Color LINE = new Color(0xD5DBE3);
    static final Color ACCENT = new Color(0x0F6E64);

    private static final int DESCRIPTION_LIMIT = 90;

    public ServiceCard(Service service, Consumer<Service> onSelect) {
        Objects.requireNonNull(service, "service");
        Objects.requireNonNull(onSelect, "onSelect");

        setLayout(new BorderLayout(0, 10));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(LINE),
                BorderFactory.createEmptyBorder(14, 14, 14, 14)));

        JPanel heading = new JPanel(new GridLayout(2, 1, 0, 2));
        heading.setOpaque(false);
        heading.add(label(service.getServiceName(), Font.BOLD, 16f, INK));
        heading.add(label(service.getProviderName(), Font.PLAIN, 12f, MUTED));

        JTextArea description = new JTextArea(shorten(service.getDescription()), 3, 20);
        description.setLineWrap(true);
        description.setWrapStyleWord(true);
        description.setEditable(false);
        description.setFocusable(false);
        description.setOpaque(false);
        description.setForeground(INK);

        JPanel facts = new JPanel(new BorderLayout());
        facts.setOpaque(false);
        facts.add(label(formatPrice(service.getPrice()), Font.BOLD, 15f, ACCENT),
                BorderLayout.WEST);
        facts.add(label(service.getDurationMin() + " min", Font.PLAIN, 13f, MUTED),
                BorderLayout.EAST);

        JButton select = new JButton("View & Book");
        select.addActionListener(e -> onSelect.accept(service));
        select.getAccessibleContext().setAccessibleName(
                "View and book " + service.getServiceName());

        JPanel footer = new JPanel(new GridLayout(2, 1, 0, 8));
        footer.setOpaque(false);
        footer.add(facts);
        footer.add(select);

        add(heading, BorderLayout.NORTH);
        add(description, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);
    }

    static JLabel label(String text, int style, float size, Color color) {
        JLabel label = new JLabel();
        label.putClientProperty("html.disable", Boolean.TRUE);
        label.setText(text);
        label.setFont(label.getFont().deriveFont(style, size));
        label.setForeground(color);
        return label;
    }

    static String formatPrice(BigDecimal price) {
        return "MWK " + new DecimalFormat("#,##0.##").format(price);
    }

    private static String shorten(String text) {
        if (text == null || text.isBlank()) {
            return "No description provided.";
        }
        String clean = text.strip();
        return clean.length() <= DESCRIPTION_LIMIT
                ? clean
                : clean.substring(0, DESCRIPTION_LIMIT).stripTrailing() + "...";
    }
}
