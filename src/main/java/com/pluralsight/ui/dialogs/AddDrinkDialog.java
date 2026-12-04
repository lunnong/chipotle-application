package com.pluralsight.ui.dialogs;

import com.pluralsight.data.Menu;
import com.pluralsight.model.Drink;
import com.pluralsight.model.DrinkSize;
import com.pluralsight.model.Product;

import javax.swing.*;
import java.awt.*;
import java.util.EnumMap;
import java.util.Map;
import java.util.Optional;

public class AddDrinkDialog extends JDialog implements ProductDialog {

    private final Map<DrinkSize, JRadioButton> sizeButtons = new EnumMap<>(DrinkSize.class);
    private final JComboBox<String> flavorBox =
            new JComboBox<>(Menu.getDrinkFlavors().toArray(new String[0]));

    private Product result = null;

    public AddDrinkDialog(Window owner) {
        super(owner, "Add Drink", ModalityType.APPLICATION_MODAL);

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));

        content.add(new JLabel("Select drink size:"));
        ButtonGroup group = new ButtonGroup();
        for (DrinkSize size : DrinkSize.values()) {
            JRadioButton button = new JRadioButton(size + String.format("  ($%.2f)", size.getPrice()));
            group.add(button);
            sizeButtons.put(size, button);
            content.add(button);
        }
        sizeButtons.get(DrinkSize.values()[0]).setSelected(true);

        content.add(Box.createRigidArea(new Dimension(0, 14)));
        content.add(new JLabel("Select flavor:"));
        content.add(Box.createRigidArea(new Dimension(0, 4)));
        flavorBox.setAlignmentX(Component.LEFT_ALIGNMENT);   // match the labels above it
        content.add(flavorBox);

        JButton addButton = new JButton("Add Drink");
        addButton.addActionListener(e -> addDrink());

        JButton cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(e -> dispose());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttons.add(cancelButton);
        buttons.add(addButton);

        setLayout(new BorderLayout());
        add(content, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);
        getRootPane().setDefaultButton(addButton);

        pack();
        setLocationRelativeTo(owner);
    }

    private DrinkSize getSelectedSize() {
        for (Map.Entry<DrinkSize, JRadioButton> entry : sizeButtons.entrySet()) {
            if (entry.getValue().isSelected()) {
                return entry.getKey();
            }
        }
        return DrinkSize.values()[0];
    }

    private void addDrink() {
        result = new Drink(getSelectedSize(), (String) flavorBox.getSelectedItem());
        dispose();
    }

    @Override
    public Optional<Product> showDialog() {
        setVisible(true);   // blocks until the dialog is closed
        return Optional.ofNullable(result);
    }
}