package com.pluralsight.model;

public enum ItemType {
    BOWL("Bowl", "Tortilla on the side"),
    BURRITO("Burrito", "Double tortilla"),
    SALAD("Salad", "No dressing");

    private final String displayName;
    private final String specialOptionName;

    ItemType(String displayName, String specialOptionName) {
        this.displayName = displayName;
        this.specialOptionName = specialOptionName;
    }

    public String getSpecialOptionName() {
        return specialOptionName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
