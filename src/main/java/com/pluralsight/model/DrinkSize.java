package com.pluralsight.model;

public enum DrinkSize {
    SMALL("Small", 3.25),
    MEDIUM("Medium", 3.55),
    LARGE("Large", 3.95);

    private final String displayName;
    private final double price;

    DrinkSize(String displayName, double price) {
        this.displayName = displayName;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
