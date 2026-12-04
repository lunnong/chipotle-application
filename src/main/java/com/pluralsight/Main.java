package com.pluralsight;

import com.pluralsight.model.*;

public class Main {
    static void main(String[] args) {
        Order order = new Order();
        Chips chips = new Chips();
        order.addProduct(chips);
        order.addProduct(new Drink(DrinkSize.MEDIUM, "Fountain Soda"));

        System.out.println(order.removeProduct(chips));    // true
        System.out.println(order.getProducts().size());    // 1
        System.out.println(order.removeProduct(chips));    // false (already gone)
    }
}
