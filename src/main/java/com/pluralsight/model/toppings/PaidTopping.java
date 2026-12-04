package com.pluralsight.model.toppings;

import com.pluralsight.model.ItemSize;
import com.pluralsight.model.ReceiptFormat;

public abstract class PaidTopping extends Topping {

    public PaidTopping(String name, ItemSize size, boolean extra) {
        super(name, size, extra);
    }

    protected abstract double getBasePrice();

    @Override
    public double getPrice() {
        return isExtra() ? getBasePrice() * 2 : getBasePrice();
    }

    @Override
    public String getReceiptText() {
        String text = getName() + ReceiptFormat.price(getBasePrice());
        if (isExtra()) {
            text += System.lineSeparator() + ReceiptFormat.INDENT
                    + "Double" + ReceiptFormat.price(getBasePrice());
        }
        return text;
    }

    @Override
    public String toString() {
        return isExtra() ? "Double " + getName() : getName();
    }
}