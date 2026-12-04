package com.pluralsight.data;

import com.pluralsight.model.toppings.PremiumTopping;

import java.util.List;

public class Menu {

    public static final String SIDE_CHIPS = "Chips";
    public static final String SIDE_MEAT = "Meat on the side";
    public static final String SIDE_PREMIUM = "Premium topping on the side";
    public static final String SIDE_TOPPING = "Topping on the side";

    public static final String NO_MEAT = "None";

    private Menu() { }

    public static List<String> getMeats() {
        return List.of("Steak", "Chicken", "Barbacoa", "Carnitas", "Sofritas");
    }

    public static List<String> getPremiumToppings() {
        return List.of("Guacamole", "Queso", PremiumTopping.VINAIGRETTE);
    }

    public static List<String> getRegularToppings() {
        return List.of("White Rice", "Brown Rice", "Black Beans", "Pinto Beans",
                "Fajita Veggies", "Mild Salsa", "Medium Salsa", "Hot Salsa",
                "Corn Salsa", "Sour Cream", "Cheese", "Lettuce");
    }

    public static List<String> getSideToppings() {
        return List.of("Mild Salsa", "Medium Salsa", "Hot Salsa",
                "Corn Salsa", "Sour Cream");
    }

    public static List<String> getSideOptions() {
        return List.of(SIDE_CHIPS, SIDE_MEAT, SIDE_PREMIUM, SIDE_TOPPING);
    }

    public static List<String> getDrinkFlavors() {
        return List.of("Coca-cola", "Coke Zero", "Diet Coke", "Dr Pepper", "Fanta",
                "Iced Tea", "Lemonade", "Hibiscus Lemonade");
    }
}