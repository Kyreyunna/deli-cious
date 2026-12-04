package com.pluralsight.delicious.model;

import java.math.BigDecimal;
import java.util.List;
//holds everything the customer adds, and works out the total
public class Order {
    List<Item>items;

    public Order(List<Item> items) {
        this.items = items;
    }

//        try {
//        BigDecimal price = drink.getPrice();
//        System.out.println("Price: " + price);
//    } catch (IllegalStateException e) {
//        System.out.println("Sorry, that drink size isn't valid. Please pick small, medium, or large.");
//    }
}
