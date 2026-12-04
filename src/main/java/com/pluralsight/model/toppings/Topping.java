package com.pluralsight.model.toppings;

import com.pluralsight.model.ItemSize;
import com.pluralsight.model.Product;
import com.pluralsight.model.ReceiptFormat;

import java.util.ArrayList;
import java.util.List;

public abstract class Topping implements Product {

    private final String name;
    private final ItemSize size;
    private final boolean extra;
    private final boolean side;

    public Topping(String name, ItemSize size, boolean extra, boolean side) {
        this.name = name;
        this.size = size;
        this.extra = extra;
        this.side = side;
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

    public boolean isSide() { return side; }

    @Override
    public String getReceiptText() {
        List<String> lines = new ArrayList<>();
        lines.add(getNameLine());
        if (extra) {
            lines.add(ReceiptFormat.INDENT + getExtraLine());
        }
        if (side) {
            lines.add(ReceiptFormat.INDENT + "On the Side");
        }
        return String.join(System.lineSeparator(), lines);
    }

    protected String getNameLine() {
        return name;
    }

    protected String getExtraLine() {
        return getExtraLabel();
    }

    protected String getExtraLabel() {
        return "Extra";
    }

    @Override
    public abstract double getPrice();

    @Override
    public String toString() {
        String text = extra ? getExtraLabel() + " " + name : name;
        return side ? text + " (side)" : text;
    }
}