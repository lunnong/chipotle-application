package com.pluralsight;

import com.pluralsight.model.Item;
import com.pluralsight.model.ItemSize;
import com.pluralsight.model.ItemType;
import com.pluralsight.model.toppings.Meat;
import com.pluralsight.model.toppings.PremiumTopping;
import com.pluralsight.model.toppings.RegularTopping;

public class Main {
    static void main(String[] args) {
        Item bowl = new Item(ItemType.BOWL, ItemSize.STANDARD);
        bowl.addTopping(new Meat("Chicken", ItemSize.STANDARD, true, false));
        bowl.addTopping(new PremiumTopping("Guacamole", ItemSize.STANDARD, false, false));
        bowl.addTopping(new RegularTopping("White Rice", ItemSize.STANDARD, false, false));
        bowl.addTopping(new RegularTopping("Sour Cream", ItemSize.STANDARD, true, false));
        bowl.addTopping(new RegularTopping("Mild Salsa", ItemSize.STANDARD, false, true));

        System.out.println(bowl.getPrice());
        System.out.println(bowl.getReceiptText());
        System.out.println(bowl);
    }
}
