package com.pluralsight.model.toppings;

import com.pluralsight.model.ItemSize;
import com.pluralsight.model.ReceiptFormat;

public abstract class PaidTopping extends Topping {

    public PaidTopping(String name, ItemSize size, boolean extra) {
        super(name, size, extra);
    }

    protected abstract double getBasePrice();

    protected abstract double getExtraPrice();

    @Override
    public double getPrice() {
        return getBasePrice() + (isExtra() ? getExtraPrice() : 0);
    }

    @Override
    public String getReceiptText() {
        String text = getName() + ReceiptFormat.price(getBasePrice());
        if (isExtra()) {
            text += System.lineSeparator() + ReceiptFormat.INDENT
                    + "Double" + ReceiptFormat.price(getExtraPrice());
        }
        return text;
    }
}