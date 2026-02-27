package ui;

import javax.swing.*;
import java.awt.*;

public class PaymentDialog extends JDialog {

    public enum PaymentStatus { PAID, PENDING, CANCELLED }

    private PaymentStatus result = PaymentStatus.CANCELLED;
    private String selectedMethod = "";
    private String proofText = "";

    public PaymentDialog(JFrame parent, double total) {
        super(parent, "Payment", true);
        initComponents(total);
    }

    private void initComponents(double total) {
        setLayout(new BorderLayout(10, 10));
        setSize(400, 450);
        setLocationRelativeTo(getParent());
        getContentPane().setBackground(Color.WHITE);

        // ── Header ──
        JLabel titleLabel = new JLabel("💳 Payment", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI Emoji", Font.BOLD, 20));
        titleLabel.setForeground(new Color(103, 58, 183));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(titleLabel, BorderLayout.NORTH);

        // ── Content ──
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));

        // Total
        JLabel totalLabel = new JLabel("Total: Rp " + String.format("%,.0f", total));
        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        totalLabel.setForeground(new Color(76, 175, 80));
        totalLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Metode pembayaran
        JLabel methodLabel = new JLabel("Pilih Metode Pembayaran:");
        methodLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        methodLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        String[] methods = {"Cash", "Transfer Bank", "GoPay", "OVO", "QRIS"};
        JComboBox<String> methodCombo = new JComboBox<>(methods);
        methodCombo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        methodCombo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        methodCombo.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Bukti pembayaran
        JLabel proofLabel = new JLabel("Bukti Pembayaran / Catatan:");
        proofLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        proofLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextArea proofArea = new JTextArea(4, 20);
        proofArea.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        proofArea.setLineWrap(true);
        proofArea.setWrapStyleWord(true);
        proofArea.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 180, 240), 1),
            BorderFactory.createEmptyBorder(8, 8, 8, 8)));
        JScrollPane proofScroll = new JScrollPane(proofArea);
        proofScroll.setAlignmentX(Component.LEFT_ALIGNMENT);
        proofScroll.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));

        // Status
        JLabel statusLabel = new JLabel("Status Pembayaran:");
        statusLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        statusLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JRadioButton paidBtn    = new JRadioButton("✅ Paid (sudah bayar)");
        JRadioButton pendingBtn = new JRadioButton("⏳ Pending (bayar nanti)");
        paidBtn.setBackground(Color.WHITE);
        pendingBtn.setBackground(Color.WHITE);
        paidBtn.setSelected(true);

        ButtonGroup statusGroup = new ButtonGroup();
        statusGroup.add(paidBtn);
        statusGroup.add(pendingBtn);

        contentPanel.add(totalLabel);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        contentPanel.add(methodLabel);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        contentPanel.add(methodCombo);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        contentPanel.add(proofLabel);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        contentPanel.add(proofScroll);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        contentPanel.add(statusLabel);
        contentPanel.add(paidBtn);
        contentPanel.add(pendingBtn);

        add(contentPanel, BorderLayout.CENTER);

        // ── Buttons ──
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        btnPanel.setBackground(Color.WHITE);

        JButton confirmBtn = new JButton("✅ Konfirmasi");
        confirmBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        confirmBtn.setBackground(new Color(103, 58, 183));
        confirmBtn.setForeground(Color.WHITE);
        confirmBtn.setFocusPainted(false);
        confirmBtn.setBorderPainted(false);
        confirmBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JButton cancelBtn = new JButton("❌ Batal");
        cancelBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        cancelBtn.setBackground(new Color(220, 220, 220));
        cancelBtn.setForeground(new Color(60, 60, 60));
        cancelBtn.setFocusPainted(false);
        cancelBtn.setBorderPainted(false);
        cancelBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        confirmBtn.addActionListener(e -> {
            selectedMethod = (String) methodCombo.getSelectedItem();
            proofText      = proofArea.getText().trim();
            result         = paidBtn.isSelected() ? PaymentStatus.PAID : PaymentStatus.PENDING;
            dispose();
        });

        cancelBtn.addActionListener(e -> {
            result = PaymentStatus.CANCELLED;
            dispose();
        });

        btnPanel.add(confirmBtn);
        btnPanel.add(cancelBtn);
        add(btnPanel, BorderLayout.SOUTH);
    }

    public PaymentStatus getResult()        { return result; }
    public String        getSelectedMethod(){ return selectedMethod; }
    public String        getProofText()     { return proofText; }
}