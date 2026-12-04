package com.pluralsight.model;

public enum ItemType {
    BOWL("Bowl"),
    BURRITO("Burrito"),
    SALAD("Salad");

    private final String displayName;

    ItemType(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
