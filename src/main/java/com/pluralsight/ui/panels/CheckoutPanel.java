
package com.pluralsight.ui.panels;

import com.pluralsight.controller.OrderController;
import com.pluralsight.ui.Navigator;
import com.pluralsight.ui.Screen;
import com.pluralsight.ui.ScreenName;

import javax.swing.*;
import java.awt.*;

public class CheckoutPanel extends JPanel implements Screen {

    private static final Color BROWN = new Color(0x45, 0x14, 0x00);

    private final OrderController controller;
    private final Navigator navigator;

    private final JTextArea receiptArea = new JTextArea();
    private final JLabel totalLabel = new JLabel();
    private final JLabel statusLabel = new JLabel(" ");
    private final JButton confirmButton = new JButton("Confirm Order");

    public CheckoutPanel(OrderController controller, Navigator navigator) {
        this.controller = controller;
        this.navigator = navigator;

        setLayout(new BorderLayout(16, 16));
        setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));
        setBackground(Color.WHITE);

        JLabel title = new JLabel("Checkout");
        title.setFont(new Font("SansSerif", Font.BOLD, 30));
        title.setForeground(BROWN);
        add(title, BorderLayout.NORTH);

        receiptArea.setEditable(false);
        receiptArea.setFocusable(false);
        receiptArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        receiptArea.setMargin(new Insets(16, 16, 16, 16));
        receiptArea.setBackground(new Color(0xFA, 0xFA, 0xFA));
        add(new JScrollPane(receiptArea), BorderLayout.CENTER);

        JPanel footer = new JPanel(new BorderLayout(12, 12));
        footer.setOpaque(false);

        JPanel summary = new JPanel();
        summary.setOpaque(false);
        summary.setLayout(new BoxLayout(summary, BoxLayout.Y_AXIS));

        totalLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        totalLabel.setForeground(BROWN);
        statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        statusLabel.setForeground(new Color(0xA0, 0x20, 0x20));

        summary.add(totalLabel);
        summary.add(Box.createRigidArea(new Dimension(0, 4)));
        summary.add(statusLabel);
        footer.add(summary, BorderLayout.CENTER);

        JButton backButton = new JButton("Back to Order");
        backButton.addActionListener(e -> navigator.showScreen(ScreenName.ORDER));

        confirmButton.setFont(new Font("SansSerif", Font.BOLD, 15));
        confirmButton.addActionListener(e -> confirmOrder());

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actions.setOpaque(false);
        actions.add(backButton);
        actions.add(confirmButton);
        footer.add(actions, BorderLayout.SOUTH);

        add(footer, BorderLayout.SOUTH);
    }

    private void refresh() {
        boolean canCheckout = controller.canCheckout();

        if (canCheckout) {
            receiptArea.setText(controller.getReceiptPreview());
            receiptArea.setCaretPosition(0);
            totalLabel.setText(String.format("Total: $%.2f", controller.getOrder().getTotal()));
            statusLabel.setText("Please review your order before confirming.");
        } else {
            receiptArea.setText("There is no valid order to check out.\nGo back and add an item to your order.");
            totalLabel.setText("Total: $0.00");
            statusLabel.setText("An order must contain at least one paid item.");
        }

        confirmButton.setEnabled(canCheckout);
    }

    private void confirmOrder() {
        int answer = JOptionPane.showConfirmDialog(
                this,
                "Confirm this order and save the receipt?",
                "Confirm Order",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (answer != JOptionPane.YES_OPTION) {
            return;
        }

        if (controller.confirmOrder()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Your order has been placed and the receipt was saved.",
                    "Order Complete",
                    JOptionPane.INFORMATION_MESSAGE
            );
            navigator.showScreen(ScreenName.HOME);
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Your receipt could not be saved. Your order has not been cleared. Please try again.",
                    "Unable to Complete Order",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    @Override
    public void onShow() {
        refresh();
    }
}
