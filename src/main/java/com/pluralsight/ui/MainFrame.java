package com.pluralsight.ui;

import com.pluralsight.controller.OrderController;
import com.pluralsight.ui.panels.HomePanel;
import com.pluralsight.ui.panels.OrderPanel;

import javax.swing.*;
import java.awt.*;
import java.util.EnumMap;
import java.util.Map;

public class MainFrame extends JFrame implements Navigator {

    private final CardLayout cards = new CardLayout();
    private final JPanel cardPanel = new JPanel(cards);
    private final Map<ScreenName, JPanel> screens = new EnumMap<>(ScreenName.class);

    // One controller shared by every screen, so they all see the same order
    private final OrderController controller = new OrderController();

    public MainFrame() {
        setTitle("Chipotle Point of Sale");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 650);
        setLocationRelativeTo(null);   // center on the screen

        addScreen(ScreenName.HOME, new HomePanel(controller, this));
        addScreen(ScreenName.ORDER, new OrderPanel(controller, this));
        addScreen(ScreenName.CHECKOUT, new PlaceholderPanel("Checkout screen: coming soon"));

        add(cardPanel);
        showScreen(ScreenName.HOME);
    }

    private void addScreen(ScreenName name, JPanel panel) {
        screens.put(name, panel);
        cardPanel.add(panel, name.name());
    }

    @Override
    public void showScreen(ScreenName name) {
        JPanel panel = screens.get(name);

        // Let the screen refresh itself before it appears
        if (panel instanceof Screen screen) {
            screen.onShow();
        }

        cards.show(cardPanel, name.name());
    }

    private static class PlaceholderPanel extends JPanel {
        PlaceholderPanel(String text) {
            setLayout(new GridBagLayout());
            add(new JLabel(text));
        }
    }
}