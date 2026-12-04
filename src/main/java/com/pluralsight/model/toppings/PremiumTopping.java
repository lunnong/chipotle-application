package com.pluralsight.model.toppings;

import com.pluralsight.model.ItemSize;

public class PremiumTopping extends PaidTopping {

    private static final double[] PRICES = {1.00, 1.50, 2.00};

    public PremiumTopping(String name, ItemSize size, boolean extra) {
        super(name, size, extra);
    }

    @Override
    protected double getBasePrice() {
        return PRICES[getSize().ordinal()];
    }

    @Override
    protected double getExtraPrice() {
        return PRICES[getSize().ordinal()];
    }
}