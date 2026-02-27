package ui;

import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class OrderHistoryPanel extends JPanel {

    private JPanel historyContainer;
    private List<OrderRecord> orders = new ArrayList<>();
    private JLabel totalLabel;

    public OrderHistoryPanel() {
        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout(0, 0));
        setBackground(Color.WHITE);

        // Header
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        headerPanel.setBackground(Color.WHITE);
        headerPanel.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(230, 230, 230)));
        JLabel headerLabel = new JLabel("🧾 Order History");
        headerLabel.setFont(new Font("Segoe UI Emoji", Font.BOLD, 18));
        headerLabel.setForeground(new Color(76, 175, 80));
        headerPanel.add(headerLabel);
        add(headerPanel, BorderLayout.NORTH);

        // History container
        historyContainer = new JPanel();
        historyContainer.setLayout(new BoxLayout(historyContainer, BoxLayout.Y_AXIS));
        historyContainer.setBackground(Color.WHITE);
        historyContainer.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(historyContainer);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollPane, BorderLayout.CENTER);

        // Footer total
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        footerPanel.setBackground(new Color(240, 248, 240));
        footerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        totalLabel = new JLabel("Total Semua Order: Rp 0");
        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        totalLabel.setForeground(new Color(76, 175, 80));
        footerPanel.add(totalLabel);
        add(footerPanel, BorderLayout.SOUTH);
    }

    public void addOrder(String summary, double total) {
        String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
        orders.add(new OrderRecord(summary, total, time));

        // Buat card order
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(new Color(245, 255, 245));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 3, 0, 0, new Color(76, 175, 80)),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, card.getPreferredSize().height));

        JLabel timeLabel = new JLabel("🕐 " + time);
        timeLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 11));
        timeLabel.setForeground(new Color(150, 150, 150));

        JTextArea summaryArea = new JTextArea(summary);
        summaryArea.setEditable(false);
        summaryArea.setBackground(new Color(245, 255, 245));
        summaryArea.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        summaryArea.setLineWrap(true);
        summaryArea.setWrapStyleWord(true);

        JLabel totalItemLabel = new JLabel("Total: Rp " + String.format("%,.0f", total));
        totalItemLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        totalItemLabel.setForeground(new Color(76, 175, 80));

        card.add(timeLabel, BorderLayout.NORTH);
        card.add(summaryArea, BorderLayout.CENTER);
        card.add(totalItemLabel, BorderLayout.SOUTH);

        historyContainer.add(card);
        historyContainer.add(Box.createVerticalStrut(8));
        historyContainer.revalidate();
        historyContainer.repaint();

        refreshTotal();
    }

    private void refreshTotal() {
        double total = orders.stream().mapToDouble(o -> o.total).sum();
        totalLabel.setText("Total Semua Order: Rp " + String.format("%,.0f", total));
    }

    public void clearHistory() {
        orders.clear();
        historyContainer.removeAll();
        historyContainer.revalidate();
        historyContainer.repaint();
        totalLabel.setText("Total Semua Order: Rp 0");
    }

    private static class OrderRecord {
        String summary;
        double total;
        String time;

        OrderRecord(String summary, double total, String time) {
            this.summary = summary;
            this.total = total;
            this.time = time;
        }
    }
}