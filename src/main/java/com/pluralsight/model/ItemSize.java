package com.pluralsight.model;

public enum ItemSize {
    KIDS("Kid's Size"),
    STANDARD("Standard Size"),
    LUNN_SIZE("Lunn's Size");

    private final String displayName;

    ItemSize(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
