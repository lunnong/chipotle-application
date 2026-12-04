package com.pluralsight.ui.components;

import com.pluralsight.model.ItemSize;
import com.pluralsight.model.toppings.Topping;

import javax.swing.*;
import java.awt.*;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.ToDoubleFunction;

// A list of toppings you can tick, each with its own Extra/Double checkbox
public class ToppingSelector extends JPanel {

    // Builds one topping. The Topping subclass constructors fit this shape,
    // so you can pass PremiumTopping::new or RegularTopping::new
    public interface ToppingFactory {
        Topping create(String name, ItemSize size, boolean extra, boolean side);
    }

    private final String title;
    private final ToppingFactory factory;
    private final ToDoubleFunction<ItemSize> priceLookup;
    private final JLabel header = new JLabel();

    private final Map<String, JCheckBox> nameBoxes = new LinkedHashMap<>();
    private final Map<String, JCheckBox> extraBoxes = new LinkedHashMap<>();
    private final Set<String> lockedExtras = new HashSet<>();

    public ToppingSelector(String title, List<String> names, String extraLabel,
                           ToppingFactory factory, ToDoubleFunction<ItemSize> priceLookup,
                           Runnable onChange) {
        this.title = title;
        this.factory = factory;
        this.priceLookup = priceLookup;

        setLayout(new BorderLayout(0, 6));
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)));

        header.setFont(new Font("SansSerif", Font.BOLD, 15));
        add(header, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(0, 2, 8, 2));
        for (String name : names) {
            JCheckBox nameBox = new JCheckBox(name);
            JCheckBox extraBox = new JCheckBox(extraLabel);
            extraBox.setEnabled(false);

            nameBox.addActionListener(e -> {
                refreshExtraBox(name);
                onChange.run();
            });
            extraBox.addActionListener(e -> onChange.run());

            nameBoxes.put(name, nameBox);
            extraBoxes.put(name, extraBox);
            grid.add(nameBox);
            grid.add(extraBox);
        }

        JPanel gridWrapper = new JPanel(new BorderLayout());
        gridWrapper.add(grid, BorderLayout.NORTH);
        add(gridWrapper, BorderLayout.CENTER);
    }

    // The Extra/Double box only works while its topping is ticked (and not locked)
    private void refreshExtraBox(String name) {
        JCheckBox nameBox = nameBoxes.get(name);
        JCheckBox extraBox = extraBoxes.get(name);

        boolean allowed = nameBox.isSelected() && !lockedExtras.contains(name);
        extraBox.setEnabled(allowed);
        if (!allowed) {
            extraBox.setSelected(false);
        }
    }

    // Updates the price shown in the header for the chosen item size
    public void setSize(ItemSize size) {
        double price = priceLookup.applyAsDouble(size);
        if (price > 0) {
            header.setText(String.format("%s \u2014 $%.2f each", title, price));
        } else {
            header.setText(title + " \u2014 included");
        }
    }

    public boolean isSelected(String name) {
        return nameBoxes.get(name).isSelected();
    }

    // Ticks or unticks a topping from code (this does not trigger onChange)
    public void setSelected(String name, boolean selected) {
        nameBoxes.get(name).setSelected(selected);
        refreshExtraBox(name);
    }

    // Allows or blocks the Extra/Double option for one topping
    public void setExtraAllowed(String name, boolean allowed) {
        if (allowed) {
            lockedExtras.remove(name);
        } else {
            lockedExtras.add(name);
        }
        refreshExtraBox(name);
    }

    public List<Topping> getToppings(ItemSize size) {
        return nameBoxes.entrySet().stream()
                .filter(entry -> entry.getValue().isSelected())
                .map(entry -> factory.create(entry.getKey(), size,
                        extraBoxes.get(entry.getKey()).isSelected(), false))
                .toList();
    }
}