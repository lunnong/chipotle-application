package com.pluralsight.model;

public class Chips implements Product {
    private static final double price = 2.75;

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Chips";
    }

    @Override
    public String getReceiptText() {
        return "Chips" + ReceiptFormat.price(getPrice());
    }
}
