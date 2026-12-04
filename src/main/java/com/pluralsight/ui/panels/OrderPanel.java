package com.pluralsight.ui.panels;

import com.pluralsight.controller.OrderController;
import com.pluralsight.model.Product;
import com.pluralsight.ui.Navigator;
import com.pluralsight.ui.Screen;
import com.pluralsight.ui.ScreenName;
import com.pluralsight.ui.dialogs.AddDrinkDialog;
import com.pluralsight.ui.dialogs.AddSideDialog;
import com.pluralsight.ui.dialogs.ProductDialog;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

public class OrderPanel extends JPanel implements Screen {

    private static final Color BROWN = new Color(0x45, 0x14, 0x00);
    private static final Dimension BUTTON_SIZE = new Dimension(190, 46);

    private final OrderController controller;
    private final Navigator navigator;

    private final DefaultListModel<Product> listModel = new DefaultListModel<>();
    private final JList<Product> productList = new JList<>(listModel) {
        // Keep rows as wide as the window, so long toppings lists wrap instead of scrolling sideways
        @Override
        public boolean getScrollableTracksViewportWidth() {
            return true;
        }
    };
    private final JLabel totalLabel = new JLabel();
    private final JButton removeButton = createButton("Remove Selected");
    private final JButton checkoutButton = createButton("Checkout");

    public OrderPanel(OrderController controller, Navigator navigator) {
        this.controller = controller;
        this.navigator = navigator;

        setLayout(new BorderLayout(16, 16));
        setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));
        setBackground(Color.WHITE);

        JLabel title = new JLabel("Your Order");
        title.setFont(new Font("SansSerif", Font.BOLD, 30));
        title.setForeground(BROWN);
        add(title, BorderLayout.NORTH);

        productList.setFont(new Font("SansSerif", Font.PLAIN, 16));
        productList.setCellRenderer(new ProductRenderer());
        productList.addListSelectionListener(e -> updateButtons());
        productList.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                // A new renderer makes the list recalculate its row heights for the new width
                productList.setCellRenderer(new ProductRenderer());
            }
        });
        add(new JScrollPane(productList), BorderLayout.CENTER);

        totalLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        totalLabel.setForeground(BROWN);
        add(totalLabel, BorderLayout.SOUTH);

        add(createButtonColumn(), BorderLayout.EAST);
    }

    private JPanel createButtonColumn() {
        JButton addEntreeButton = createButton("Add Entree");
        addEntreeButton.addActionListener(e -> addEntree());

        JButton addDrinkButton = createButton("Add Drink");
        addDrinkButton.addActionListener(e -> openDialog(new AddDrinkDialog(getOwnerWindow())));

        JButton addSideButton = createButton("Add Side");
        addSideButton.addActionListener(e -> openDialog(new AddSideDialog(getOwnerWindow())));

        removeButton.addActionListener(e -> removeSelected());
        checkoutButton.addActionListener(e -> navigator.showScreen(ScreenName.CHECKOUT));

        JButton cancelButton = createButton("Cancel Order");
        cancelButton.addActionListener(e -> cancelOrder());

        JPanel column = new JPanel();
        column.setOpaque(false);
        column.setLayout(new BoxLayout(column, BoxLayout.Y_AXIS));
        column.add(addEntreeButton);
        column.add(Box.createRigidArea(new Dimension(0, 10)));
        column.add(addDrinkButton);
        column.add(Box.createRigidArea(new Dimension(0, 10)));
        column.add(addSideButton);
        column.add(Box.createRigidArea(new Dimension(0, 24)));
        column.add(removeButton);
        column.add(Box.createVerticalGlue());
        column.add(checkoutButton);
        column.add(Box.createRigidArea(new Dimension(0, 10)));
        column.add(cancelButton);
        return column;
    }

    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("SansSerif", Font.BOLD, 15));
        button.setPreferredSize(BUTTON_SIZE);
        button.setMaximumSize(BUTTON_SIZE);
        return button;
    }

    private Window getOwnerWindow() {
        return SwingUtilities.getWindowAncestor(this);
    }

    // TEMPORARY: replaced by AddItemDialog in the next commit
    private void addEntree() {
        JOptionPane.showMessageDialog(this, "The entree builder is coming in the next commit.");
    }

    // Opens any Add dialog the same way, then adds whatever the customer chose
    private void openDialog(ProductDialog dialog) {
        dialog.showDialog().ifPresent(product -> {
            controller.addProduct(product);
            refresh();
            productList.ensureIndexIsVisible(listModel.size() - 1);   // newest item is last
        });
    }

    private void removeSelected() {
        Product selected = productList.getSelectedValue();
        if (selected != null) {
            controller.removeProduct(selected);
            refresh();
        }
    }

    private void cancelOrder() {
        int answer = JOptionPane.showConfirmDialog(this,
                "Cancel this order and go back to the home screen?",
                "Cancel Order", JOptionPane.YES_NO_OPTION);

        if (answer == JOptionPane.YES_OPTION) {
            controller.cancelOrder();
            navigator.showScreen(ScreenName.HOME);
        }
    }

    // Reloads the list, total and button states from the current order
    private void refresh() {
        listModel.clear();
        double total = 0;

        if (controller.hasOrder()) {
            controller.getOrder().getProducts().forEach(listModel::addElement);
            total = controller.getOrder().getTotal();
        }

        totalLabel.setText(String.format("Total: $%.2f", total));
        updateButtons();
    }

    private void updateButtons() {
        removeButton.setEnabled(productList.getSelectedValue() != null);
        checkoutButton.setEnabled(controller.canCheckout());
    }

    @Override
    public void onShow() {
        refresh();
    }

    // Draws each row as wrapped text on the left and the price on the right
    private static class ProductRenderer extends JPanel implements ListCellRenderer<Product> {

        private final JTextArea text = new JTextArea();
        private final JLabel price = new JLabel();

        ProductRenderer() {
            super(new BorderLayout(12, 0));
            setBorder(BorderFactory.createEmptyBorder(6, 8, 6, 8));

            text.setLineWrap(true);
            text.setWrapStyleWord(true);
            text.setOpaque(false);
            text.setFont(new Font("SansSerif", Font.PLAIN, 16));

            price.setFont(new Font("SansSerif", Font.BOLD, 16));
            price.setVerticalAlignment(SwingConstants.TOP);

            add(text, BorderLayout.CENTER);
            add(price, BorderLayout.EAST);
        }

        @Override
        public Component getListCellRendererComponent(JList<? extends Product> list, Product product,
                                                      int index, boolean isSelected, boolean cellHasFocus) {
            text.setText(product.toString());
            price.setText(String.format("$%.2f", product.getPrice()));

            setBackground(isSelected ? list.getSelectionBackground() : list.getBackground());
            Color foreground = isSelected ? list.getSelectionForeground() : list.getForeground();
            text.setForeground(foreground);
            price.setForeground(foreground);

            // Give the text its real width so the row is exactly as tall as the wrapped text needs
            int textWidth = (list.getWidth() > 0 ? list.getWidth() : 600) - 110;
            text.setSize(new Dimension(Math.max(200, textWidth), Short.MAX_VALUE));
            return this;
        }
    }
}