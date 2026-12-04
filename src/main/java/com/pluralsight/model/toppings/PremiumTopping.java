package com.pluralsight.model.toppings;

import com.pluralsight.model.ItemSize;

public class PremiumTopping extends PaidTopping {

    private static final double[] PRICES = {1.00, 1.50, 2.00};
    public static final String VINAIGRETTE = "Vinaigrette";

    public PremiumTopping(String name, ItemSize size, boolean extra, boolean side) {
        super(name, size, extra, side);
    }

    public static double priceFor(ItemSize size) {
        return PRICES[size.ordinal()];
    }

    @Override
    protected double getBasePrice() {
        return priceFor(getSize());
    }
}