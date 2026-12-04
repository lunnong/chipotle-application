package com.pluralsight.model.toppings;

import com.pluralsight.model.ItemSize;

public class RegularTopping extends Topping {

    public RegularTopping(String name, ItemSize size, boolean extra, boolean side) {
        super(name, size, extra, side);
    }

    @Override
    public double getPrice() {
        return 0;
    }
}