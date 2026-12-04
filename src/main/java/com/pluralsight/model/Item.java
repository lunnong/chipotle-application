package com.pluralsight.model;

import com.pluralsight.model.toppings.PremiumTopping;
import com.pluralsight.model.toppings.RegularTopping;
import com.pluralsight.model.toppings.Topping;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Item implements Product {

    private static final double[] BASE_PRICES = {6.00, 7.50, 10.00};

    private final ItemType type;
    private final ItemSize size;
    private final List<Topping> toppings;
    private boolean specialized;

    public Item(ItemType type, ItemSize size) {
        this.type = type;
        this.size = size;
        this.toppings = new ArrayList<>();
        this.specialized = false;

        if (type == ItemType.SALAD) {
            addIncludedDressing();
        }
    }

    public ItemType getType() {
        return type;
    }

    public ItemSize getSize() {
        return size;
    }

    public boolean isSpecialized() {
        return specialized;
    }

    public void setSpecialized(boolean specialized) {
        this.specialized = specialized;

        if (type == ItemType.SALAD) {
            boolean hasDressing = toppings.stream()
                    .anyMatch(t -> t.getName().equals(PremiumTopping.VINAIGRETTE));
            if (specialized && hasDressing) {
                removeTopping(PremiumTopping.VINAIGRETTE);
            } else if (!specialized && !hasDressing) {
                addIncludedDressing();
            }
        }
    }

    public List<Topping> getToppings() {
        return Collections.unmodifiableList(toppings);
    }

    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    public void removeTopping(String toppingName) {
        toppings.removeIf(t -> t.getName().equals(toppingName));
    }

    public String getSpecialOptionName() {
        return type.getSpecialOptionName();
    }

    public static double basePriceFor(ItemSize size) { return BASE_PRICES[size.ordinal()]; }

    private double getBasePrice() {
        return basePriceFor(size);
    }

    private void addIncludedDressing() {
        toppings.add(new RegularTopping(PremiumTopping.VINAIGRETTE, size, false, false));
    }

    @Override
    public double getPrice() {
        double toppingTotal = toppings.stream()
                .mapToDouble(Topping::getPrice)
                .sum();
        return getBasePrice() + toppingTotal;
    }

    @Override
    public String getReceiptText() {
        List<String> lines = new ArrayList<>();
        lines.add(type.toString());
        lines.add(ReceiptFormat.INDENT + size + ReceiptFormat.price(getBasePrice()));

        toppings.stream()
                .flatMap(t -> t.getReceiptText().lines())
                .map(line -> ReceiptFormat.INDENT + line)
                .forEach(lines::add);

        if (specialized) {
            lines.add(ReceiptFormat.INDENT + getSpecialOptionName());
        }

        return String.join(System.lineSeparator(), lines);
    }

    @Override
    public String toString() {
        StringBuilder description = new StringBuilder();
        description.append(size).append(" ").append(type);

        if (!toppings.isEmpty()) {
            String toppingList = toppings.stream()
                    .map(Topping::toString)
                    .collect(Collectors.joining(", "));
            description.append(": ").append(toppingList);
        }

        if (specialized) {
            description.append(" [").append(getSpecialOptionName()).append("]");
        }

        return description.toString();
    }
}