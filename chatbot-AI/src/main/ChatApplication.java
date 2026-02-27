package main;

import controller.ChatController;
import java.awt.*;
import javax.swing.*;
import ui.BuyerPanel;
import ui.OrderHistoryPanel;
import ui.SellerPanel;

/**
 * Main Application - Entry point for the multi-session chat application
 * 
 * ARCHITECTURE:
 * - MVC Pattern: Model (ChatRequest), View (BuyerPanel, SellerPanel),
 * Controller (ChatController)
 * - Mediator Pattern: ChatController mediates between buyer and seller panels
 * - Service Layer: SellerAIService provides AI functionality
 * 
 * NEW FEATURES:
 * - Multi-session support (REQ-1, REQ-2, REQ-3...)
 * - Color-coded message bubbles (blue, yellow, green)
 * - Circular send buttons
 * - AI suggestions per form field
 */
public class ChatApplication {
    private ChatController controller;
    private BuyerPanel buyerPanel;
    private SellerPanel[] sellerPanels = new SellerPanel[3];
    private JFrame buyerFrame;
    private JFrame[] sellerFrames = new JFrame[3];
    private OrderHistoryPanel historyPanel;
    private JFrame historyFrame;
    

    public ChatApplication() {
        initComponents();
    }

   private void initComponents() {
    controller = new ChatController();
    buyerPanel = new BuyerPanel();
    controller.setBuyerPanel(buyerPanel);

     // History Window
    historyPanel = new OrderHistoryPanel();
    historyFrame = new JFrame("Order History");
    historyFrame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
    JPanel historyContainer2 = new JPanel(new BorderLayout());
    historyContainer2.setBackground(new Color(225, 235, 245));
    historyContainer2.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
    historyContainer2.add(historyPanel);
    historyFrame.add(historyContainer2);
    historyFrame.setSize(500, 750);
    historyFrame.setLocation(50, 100);
    controller.setHistoryPanel(historyPanel);

    String[][] sellerInfo = {
        {"Seller 1", "081234567891", "@seller_one"},
        {"Seller 2", "081234567892", "@seller_two"},
        {"Seller 3", "081234567893", "@seller_three"}
    };

    for (int i = 0; i < 3; i++) {
        sellerPanels[i] = new SellerPanel(sellerInfo[i][0], sellerInfo[i][1], sellerInfo[i][2]);
        controller.setSellerPanel(sellerPanels[i], i);

        sellerFrames[i] = new JFrame(sellerInfo[i][0] + " Dashboard");
        sellerFrames[i].setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel container = new JPanel(new BorderLayout());
        container.setBackground(new Color(225, 235, 245));
        container.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        container.add(sellerPanels[i]);
        sellerFrames[i].add(container);
        sellerFrames[i].setJMenuBar(createMenuBar(sellerFrames[i]));
        sellerFrames[i].setSize(500, 750);
        sellerFrames[i].setLocationRelativeTo(null);
    }

    buyerFrame = new JFrame("Buyer Chat");
    buyerFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    JPanel buyerContainer = new JPanel(new BorderLayout());
    buyerContainer.setBackground(new Color(225, 235, 245));
    buyerContainer.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
    buyerContainer.add(buyerPanel);
    buyerFrame.add(buyerContainer);
    buyerFrame.setJMenuBar(createMenuBar(buyerFrame));
    buyerFrame.setSize(550, 750);
    buyerFrame.setLocation(50, 100);
}  
private JMenuBar createMenuBar(JFrame parentFrame) {
    JMenuBar menuBar = new JMenuBar();

    JMenu fileMenu = new JMenu("File");

    JMenuItem clearItem = new JMenuItem("Clear All Chats");
    clearItem.addActionListener(e -> controller.clearAllChats());

   JMenuItem historyItem = new JMenuItem("Order History");
    historyItem.addActionListener(e -> historyFrame.setVisible(true));

    JMenuItem exitItem = new JMenuItem("Exit");
    exitItem.addActionListener(e -> System.exit(0));

    fileMenu.add(clearItem);
    fileMenu.addSeparator();
    fileMenu.add(historyItem);
    fileMenu.addSeparator();
    fileMenu.add(exitItem);

    JMenu helpMenu = new JMenu("Help");
    JMenuItem aboutItem = new JMenuItem("About");
    aboutItem.addActionListener(e -> showAboutDialog(parentFrame));
    helpMenu.add(aboutItem);

    menuBar.add(fileMenu);
    menuBar.add(helpMenu);
    return menuBar;
}

    private void showAboutDialog(JFrame parent) {
        String message = "Multi-Session Chat System\n\n" +
                "Features:\n" +
                "• Multi-session buyer-seller communication\n" +
                "• AI-powered seller assistant (per field)\n" +
                "• Color-coded message bubbles\n" +
                "• Individual form field submission\n\n" +
                "Architecture:\n" +
                "• MVC Pattern\n" +
                "• Mediator Pattern (ChatController)\n" +
                "• Service Layer (SellerAIService)\n\n" +
                "How to use:\n" +
                "1. Buyer sends messages\n" +
                "2. Each message creates a new request (REQ-1, REQ-2...)\n" +
                "3. AI auto-fills seller form fields\n" +
                "4. Seller can edit and submit each field individually\n" +
                "5. Green submit button per field\n\n" +
                "Built with Java Swing";

        JOptionPane.showMessageDialog(parent, message, "About", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        // Set look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Create and show application
        SwingUtilities.invokeLater(() -> {
            ChatApplication app = new ChatApplication();
            app.buyerFrame.setVisible(true);
        for (JFrame sf : app.sellerFrames) {
        sf.setVisible(true);
}

            System.out.println("==============================================");
            System.out.println("Multi-Session Chat System Started");
            System.out.println("==============================================");
            System.out.println("AI Service: SellerAIService (Mock Rule-Based)");
            System.out.println("Architecture: MVC + Mediator Pattern");
            System.out.println("Features: Multi-session, AI per field");
            System.out.println("==============================================\n");
        });
    }
}