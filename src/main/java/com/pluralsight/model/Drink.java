package com.pluralsight.model;

public class Drink implements Product {

    private final DrinkSize size;
    private final String flavor;

    public Drink(DrinkSize size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    public DrinkSize getSize() {
        return size;
    }

    public String getFlavor() {
        return flavor;
    }

    @Override
    public double getPrice() {
        return size.getPrice();
    }

    @Override
    public String getReceiptText() {
        return size + " " + flavor + ReceiptFormat.price(getPrice());
    }

    @Override
    public String toString() {
        return size + " " + flavor;
    }
}