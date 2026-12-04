package com.pluralsight.model.toppings;

import com.pluralsight.model.ItemSize;

public class Meat extends PaidTopping {

    private static final double[] PRICES = {2.00, 3.00, 4.00};

    public Meat(String name, ItemSize size, boolean extra) {
        super(name, size, extra);
    }

    @Override
    protected double getBasePrice() {
        return PRICES[getSize().ordinal()];
    }

    @Override
    protected double getExtraPrice() {
        return PRICES[getSize().ordinal() * 2];
    }
}