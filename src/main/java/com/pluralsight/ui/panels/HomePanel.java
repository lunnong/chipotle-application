package com.pluralsight.ui.panels;

import com.pluralsight.controller.OrderController;
import com.pluralsight.ui.Navigator;
import com.pluralsight.ui.Screen;
import com.pluralsight.ui.ScreenName;

import javax.swing.*;
import java.awt.*;

public class HomePanel extends JPanel implements Screen {

    private static final Color BROWN = new Color(0x45, 0x14, 0x00);
    private static final Dimension BUTTON_SIZE = new Dimension(260, 56);

    private final OrderController controller;
    private final Navigator navigator;

    public HomePanel(OrderController controller, Navigator navigator) {
        this.controller = controller;
        this.navigator = navigator;

        setLayout(new GridBagLayout());
        setBackground(Color.WHITE);

        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("CHIPOTLE");
        title.setFont(new Font("SansSerif", Font.BOLD, 56));
        title.setForeground(BROWN);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Point of Sale");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 22));
        subtitle.setForeground(Color.GRAY);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton newOrderButton = createButton("1) New Order");
        newOrderButton.addActionListener(e -> startNewOrder());

        JButton exitButton = createButton("0) Exit");
        exitButton.addActionListener(e -> System.exit(0));

        content.add(title);
        content.add(subtitle);
        content.add(Box.createRigidArea(new Dimension(0, 40)));
        content.add(newOrderButton);
        content.add(Box.createRigidArea(new Dimension(0, 16)));
        content.add(exitButton);

        add(content);
    }

    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("SansSerif", Font.BOLD, 18));
        button.setPreferredSize(BUTTON_SIZE);
        button.setMaximumSize(BUTTON_SIZE);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        return button;
    }

    private void startNewOrder() {
        controller.startOrder();
        navigator.showScreen(ScreenName.ORDER);
    }

    @Override
    public void onShow() {
        // Nothing to refresh on the home screen
    }
}