package com.pluralsight.delicious.model;

import java.math.BigDecimal;
import java.util.List;
//holds everything the customer adds, and works out the total
public class Order {
    List<Item>items;

    public Order(List<Item> items) {
        this.items = items;
    }

    public void add(Item item) {
        items.add(item);
    }


    public BigDecimal getTotal() {
        BigDecimal total = BigDecimal.ZERO;
        //to get the total I need to loop through the item list and then add each item together?
        for (Item item : items) {
            total = item.getPrice();

        }
        return total;
    }



//        try {
//        BigDecimal price = drink.getPrice();
//        System.out.println("Price: " + price);
//    } catch (IllegalStateException e) {
//        System.out.println("Sorry, that drink size isn't valid. Please pick small, medium, or large.");
//    }
}
