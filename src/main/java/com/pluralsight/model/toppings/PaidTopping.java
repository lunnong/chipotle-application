package com.pluralsight.model.toppings;

import com.pluralsight.model.ItemSize;
import com.pluralsight.model.ReceiptFormat;

public abstract class PaidTopping extends Topping {

    public PaidTopping(String name, ItemSize size, boolean extra, boolean side) {
        super(name, size, extra, side);
    }

    protected abstract double getBasePrice();

    @Override
    public double getPrice() {
        return isExtra() ? getBasePrice() * 2 : getBasePrice();
    }

    @Override
    protected String getNameLine() {
        return getName() + ReceiptFormat.price(getBasePrice());
    }

    @Override
    protected String getExtraLine() {
        return getExtraLabel() + ReceiptFormat.price(getBasePrice());
    }

    @Override
    protected String getExtraLabel() {
        return "Double";
    }
}