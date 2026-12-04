package com.pluralsight.ui.components;

import com.pluralsight.data.Menu;
import com.pluralsight.model.ItemSize;
import com.pluralsight.model.toppings.Meat;
import com.pluralsight.model.toppings.Topping;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// Pick exactly one meat (or "None"), with an optional Double
public class MeatSelector extends JPanel {

    private final ButtonGroup group = new ButtonGroup();
    private final JLabel header = new JLabel();
    private final JCheckBox doubleBox = new JCheckBox("Double");

    public MeatSelector(Runnable onChange) {
        setLayout(new BorderLayout(0, 6));
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)));

        header.setFont(new Font("SansSerif", Font.BOLD, 15));
        add(header, BorderLayout.NORTH);

        List<String> options = new ArrayList<>(Menu.getMeats());
        options.add(Menu.NO_MEAT);

        JPanel radios = new JPanel(new GridLayout(0, 1));
        for (String option : options) {
            JRadioButton button = new JRadioButton(option);
            button.setActionCommand(option);
            button.addActionListener(e -> {
                boolean hasMeat = !option.equals(Menu.NO_MEAT);
                doubleBox.setEnabled(hasMeat);
                if (!hasMeat) {
                    doubleBox.setSelected(false);
                }
                onChange.run();
            });
            group.add(button);
            radios.add(button);

            if (option.equals(Menu.NO_MEAT)) {
                button.setSelected(true);
            }
        }

        JPanel radioWrapper = new JPanel(new BorderLayout());
        radioWrapper.add(radios, BorderLayout.NORTH);
        add(radioWrapper, BorderLayout.CENTER);

        doubleBox.setEnabled(false);
        doubleBox.addActionListener(e -> onChange.run());
        add(doubleBox, BorderLayout.SOUTH);
    }

    // Updates the price shown in the header for the chosen item size
    public void setSize(ItemSize size) {
        header.setText(String.format("Meat \u2014 $%.2f", Meat.priceFor(size)));
    }

    // Empty if "None" is selected
    public Optional<Topping> getTopping(ItemSize size) {
        String choice = group.getSelection().getActionCommand();
        if (choice.equals(Menu.NO_MEAT)) {
            return Optional.empty();
        }
        return Optional.of(new Meat(choice, size, doubleBox.isSelected(), false));
    }
}