package com.pluralsight.model.toppings;

import com.pluralsight.model.ItemSize;
import com.pluralsight.model.Priceable;
import com.pluralsight.model.ReceiptFormat;

public abstract class Topping implements Priceable {

    private final String name;
    private final ItemSize size;
    private final boolean extra;

    public Topping(String name, ItemSize size, boolean extra) {
        this.name = name;
        this.size = size;
        this.extra = extra;
    }

    public String getName() {
        return name;
    }

    public ItemSize getSize() {
        return size;
    }

    public boolean isExtra() {
        return extra;
    }


    public String getReceiptText() {
        String text = name;
        if (extra) {
            text += System.lineSeparator() + ReceiptFormat.INDENT + "Double";
        }
        return text;
    }

    @Override
    public abstract double getPrice();

    @Override
    public String toString() {
        return extra ? "Double " + name : name;
    }
}