package com.pluralsight.model;

public final class ReceiptFormat {

    public static final String INDENT = "   ";

    private ReceiptFormat() { }

    public static String price(double amount) {
        return amount > 0 ? String.format(" (%.2f)", amount) : "";
    }
}