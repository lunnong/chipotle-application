package com.pluralsight.ui.dialogs;

import com.pluralsight.data.Menu;
import com.pluralsight.model.Chips;
import com.pluralsight.model.ItemSize;
import com.pluralsight.model.Product;
import com.pluralsight.model.toppings.Meat;
import com.pluralsight.model.toppings.PremiumTopping;
import com.pluralsight.model.toppings.RegularTopping;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Optional;

public class AddSideDialog extends JDialog implements ProductDialog {

    // The side screen doesn't ask for a size, so paid toppings are priced as Standard
    private static final ItemSize SIDE_SIZE = ItemSize.STANDARD;

    private final ButtonGroup optionGroup = new ButtonGroup();
    private final JPanel choicePanel = new JPanel();
    private final JLabel choiceLabel = new JLabel();
    private final JComboBox<String> choiceBox = new JComboBox<>();
    private final JLabel priceLabel = new JLabel();

    private Product result = null;

    public AddSideDialog(Window owner) {
        super(owner, "Add Side", ModalityType.APPLICATION_MODAL);

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));

        content.add(new JLabel("Select a side:"));
        for (String option : Menu.getSideOptions()) {
            JRadioButton button = new JRadioButton(option);
            button.setActionCommand(option);
            button.addActionListener(e -> updateChoices(e.getActionCommand()));
            optionGroup.add(button);
            content.add(button);
        }

        choicePanel.setLayout(new BoxLayout(choicePanel, BoxLayout.Y_AXIS));
        choicePanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        choicePanel.add(Box.createRigidArea(new Dimension(0, 14)));
        choiceLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        choiceBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        choicePanel.add(choiceLabel);
        choicePanel.add(Box.createRigidArea(new Dimension(0, 4)));
        choicePanel.add(choiceBox);
        content.add(choicePanel);

        content.add(Box.createRigidArea(new Dimension(0, 14)));
        content.add(priceLabel);

        JButton addButton = new JButton("Add Side");
        addButton.addActionListener(e -> addSide());

        JButton cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(e -> dispose());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttons.add(cancelButton);
        buttons.add(addButton);

        setLayout(new BorderLayout());
        add(content, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);
        getRootPane().setDefaultButton(addButton);

        // Start with chips selected
        optionGroup.getElements().nextElement().setSelected(true);
        updateChoices(Menu.SIDE_CHIPS);

        setLocationRelativeTo(owner);
    }

    // Shows the right second choice (and price) for the selected side
    private void updateChoices(String option) {
        choiceBox.removeAllItems();

        if (option.equals(Menu.SIDE_MEAT)) {
            fillChoices("Choose a meat:", Menu.getMeats());
            priceLabel.setText(String.format("Price: $%.2f", Meat.priceFor(SIDE_SIZE)));
        } else if (option.equals(Menu.SIDE_PREMIUM)) {
            fillChoices("Choose a premium topping:", Menu.getPremiumToppings());
            priceLabel.setText(String.format("Price: $%.2f", PremiumTopping.priceFor(SIDE_SIZE)));
        } else if (option.equals(Menu.SIDE_TOPPING)) {
            fillChoices("Choose a topping:", Menu.getSideToppings());
            priceLabel.setText("Price: Free");
        } else {
            choicePanel.setVisible(false);   // chips have nothing else to choose
            priceLabel.setText(String.format("Price: $%.2f", new Chips().getPrice()));
        }

        pack();
    }

    private void fillChoices(String labelText, List<String> choices) {
        choiceLabel.setText(labelText);
        for (String choice : choices) {
            choiceBox.addItem(choice);
        }
        choicePanel.setVisible(true);
    }

    private void addSide() {
        String option = optionGroup.getSelection().getActionCommand();
        String name = (String) choiceBox.getSelectedItem();

        if (option.equals(Menu.SIDE_MEAT)) {
            result = new Meat(name, SIDE_SIZE, false, true);
        } else if (option.equals(Menu.SIDE_PREMIUM)) {
            result = new PremiumTopping(name, SIDE_SIZE, false, true);
        } else if (option.equals(Menu.SIDE_TOPPING)) {
            result = new RegularTopping(name, SIDE_SIZE, false, true);
        } else {
            result = new Chips();
        }
        dispose();
    }

    @Override
    public Optional<Product> showDialog() {
        setVisible(true);   // blocks until the dialog is closed
        return Optional.ofNullable(result);
    }
}