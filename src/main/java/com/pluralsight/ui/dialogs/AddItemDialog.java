package com.pluralsight.ui.dialogs;

import com.pluralsight.data.Menu;
import com.pluralsight.model.Item;
import com.pluralsight.model.ItemSize;
import com.pluralsight.model.ItemType;
import com.pluralsight.model.Product;
import com.pluralsight.model.toppings.PremiumTopping;
import com.pluralsight.model.toppings.RegularTopping;
import com.pluralsight.ui.components.MeatSelector;
import com.pluralsight.ui.components.ToppingSelector;

import javax.swing.*;
import java.awt.*;
import java.util.EnumMap;
import java.util.Map;
import java.util.Optional;

public class AddItemDialog extends JDialog implements ProductDialog {

    private final Map<ItemType, JRadioButton> typeButtons = new EnumMap<>(ItemType.class);
    private final Map<ItemSize, JRadioButton> sizeButtons = new EnumMap<>(ItemSize.class);
    private final Map<ItemType, JCheckBox> specialBoxes = new EnumMap<>(ItemType.class);

    private final MeatSelector meatSelector = new MeatSelector(this::updatePrice);
    private final ToppingSelector premiumSelector = new ToppingSelector(
            "Premium Toppings", Menu.getPremiumToppings(), "Double",
            PremiumTopping::new, PremiumTopping::priceFor, this::onPremiumChanged);
    private final ToppingSelector regularSelector = new ToppingSelector(
            "Other Toppings", Menu.getRegularToppings(), "Extra",
            RegularTopping::new, size -> 0.0, this::updatePrice);
    private final JLabel priceLabel = new JLabel();

    private boolean wasSalad = false;
    private Product result = null;

    public AddItemDialog(Window owner) {
        super(owner, "Add Entree", ModalityType.APPLICATION_MODAL);

        setLayout(new BorderLayout(12, 12));
        ((JComponent) getContentPane()).setBorder(BorderFactory.createEmptyBorder(14, 18, 14, 18));

        add(createTopPanel(), BorderLayout.NORTH);
        add(createToppingsPanel(), BorderLayout.CENTER);
        add(createBottomPanel(), BorderLayout.SOUTH);

        // Defaults: the first type, Standard size, no meat
        typeButtons.get(ItemType.values()[0]).setSelected(true);
        sizeButtons.get(ItemSize.STANDARD).setSelected(true);
        onSizeChanged();
        onTypeChanged();

        pack();
        setLocationRelativeTo(owner);
    }

    // ----- building the screen -----

    private JPanel createTopPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 1, 0, 6));

        JPanel typeRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        typeRow.add(boldLabel("Type:"));
        ButtonGroup typeGroup = new ButtonGroup();
        for (ItemType type : ItemType.values()) {
            JRadioButton button = new JRadioButton(type.toString());
            button.addActionListener(e -> onTypeChanged());
            typeGroup.add(button);
            typeButtons.put(type, button);
            typeRow.add(button);
        }

        JPanel sizeRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        sizeRow.add(boldLabel("Size:"));
        ButtonGroup sizeGroup = new ButtonGroup();
        for (ItemSize size : ItemSize.values()) {
            JRadioButton button = new JRadioButton(size + String.format("  ($%.2f)", Item.basePriceFor(size)));
            button.addActionListener(e -> onSizeChanged());
            sizeGroup.add(button);
            sizeButtons.put(size, button);
            sizeRow.add(button);
        }

        panel.add(typeRow);
        panel.add(sizeRow);
        return panel;
    }

    private JPanel createToppingsPanel() {
        JPanel left = new JPanel(new BorderLayout(0, 12));
        left.add(meatSelector, BorderLayout.NORTH);
        JPanel premiumWrapper = new JPanel(new BorderLayout());
        premiumWrapper.add(premiumSelector, BorderLayout.NORTH);
        left.add(premiumWrapper, BorderLayout.CENTER);

        JPanel right = new JPanel(new BorderLayout());
        right.add(regularSelector, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(1, 2, 14, 0));
        panel.add(left);
        panel.add(right);
        return panel;
    }

    private JPanel createBottomPanel() {
        JPanel specialRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        specialRow.add(boldLabel("Special:"));
        for (ItemType type : ItemType.values()) {
            JCheckBox box = new JCheckBox(type.getSpecialOptionName());
            box.addActionListener(e -> onSpecialChanged(type));
            specialBoxes.put(type, box);
            specialRow.add(box);
        }

        priceLabel.setFont(new Font("SansSerif", Font.BOLD, 20));

        JButton addButton = new JButton("Add to Order");
        addButton.addActionListener(e -> addItem());

        JButton cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(e -> dispose());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttons.add(cancelButton);
        buttons.add(addButton);
        getRootPane().setDefaultButton(addButton);

        JPanel bottomRow = new JPanel(new BorderLayout());
        bottomRow.add(priceLabel, BorderLayout.WEST);
        bottomRow.add(buttons, BorderLayout.EAST);

        JPanel panel = new JPanel(new BorderLayout(0, 10));
        panel.add(specialRow, BorderLayout.NORTH);
        panel.add(bottomRow, BorderLayout.SOUTH);
        return panel;
    }

    private JLabel boldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.BOLD, 15));
        return label;
    }

    // ----- reacting to the customer -----

    private ItemType getSelectedType() {
        return getSelected(typeButtons);
    }

    private ItemSize getSelectedSize() {
        return getSelected(sizeButtons);
    }

    private <T> T getSelected(Map<T, JRadioButton> buttons) {
        for (Map.Entry<T, JRadioButton> entry : buttons.entrySet()) {
            if (entry.getValue().isSelected()) {
                return entry.getKey();
            }
        }
        return null;
    }

    private void onSizeChanged() {
        ItemSize size = getSelectedSize();
        meatSelector.setSize(size);
        premiumSelector.setSize(size);
        regularSelector.setSize(size);
        updatePrice();
    }

    private void onTypeChanged() {
        ItemType type = getSelectedType();

        // Only the special option for the chosen type can be clicked
        for (Map.Entry<ItemType, JCheckBox> entry : specialBoxes.entrySet()) {
            boolean matches = entry.getKey() == type;
            entry.getValue().setEnabled(matches);
            if (!matches) {
                entry.getValue().setSelected(false);
            }
        }

        // A salad comes with vinaigrette already ticked, and you can't double it.
        // Only reset it when switching to or from a salad, so a bowl and a burrito keep their choices.
        boolean salad = type == ItemType.SALAD;
        if (salad != wasSalad) {
            premiumSelector.setSelected(PremiumTopping.VINAIGRETTE, salad);
            premiumSelector.setExtraAllowed(PremiumTopping.VINAIGRETTE, !salad);
            wasSalad = salad;
        }

        updatePrice();
    }

    // On a salad, unticking vinaigrette is the same as choosing "No dressing"
    private void onPremiumChanged() {
        if (getSelectedType() == ItemType.SALAD) {
            boolean hasDressing = premiumSelector.isSelected(PremiumTopping.VINAIGRETTE);
            specialBoxes.get(ItemType.SALAD).setSelected(!hasDressing);
        }
        updatePrice();
    }

    // ...and choosing "No dressing" unticks vinaigrette
    private void onSpecialChanged(ItemType type) {
        if (type == ItemType.SALAD) {
            boolean noDressing = specialBoxes.get(ItemType.SALAD).isSelected();
            premiumSelector.setSelected(PremiumTopping.VINAIGRETTE, !noDressing);
        }
        updatePrice();
    }

    // Builds the item exactly as the form currently describes it
    private Item buildItem() {
        ItemType type = getSelectedType();
        ItemSize size = getSelectedSize();

        Item item = new Item(type, size);   // a salad starts with its free vinaigrette

        meatSelector.getTopping(size).ifPresent(item::addTopping);

        // The Item adds a salad's vinaigrette itself, so skip the premium one on salads
        premiumSelector.getToppings(size).stream()
                .filter(t -> !(type == ItemType.SALAD && t.getName().equals(PremiumTopping.VINAIGRETTE)))
                .forEach(item::addTopping);

        regularSelector.getToppings(size).forEach(item::addTopping);

        if (specialBoxes.get(type).isSelected()) {
            item.setSpecialized(true);   // on a salad this removes the vinaigrette
        }
        return item;
    }

    private void updatePrice() {
        priceLabel.setText(String.format("Item price: $%.2f", buildItem().getPrice()));
    }

    private void addItem() {
        result = buildItem();
        dispose();
    }

    @Override
    public Optional<Product> showDialog() {
        setVisible(true);   // blocks until the dialog is closed
        return Optional.ofNullable(result);
    }
}