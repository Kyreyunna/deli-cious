package com.pluralsight.delicious.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

//holds everything the customer adds, and works out the total
public class Order {
    private List<Item> items = new ArrayList<>();

    public Order(List<Item> items) {
        this.items = items;
    }

    public Order() {

    }

    public void add(Item item) {
        items.add(item);
    }


    public BigDecimal getTotal() {
        BigDecimal total = BigDecimal.ZERO;
        //to get the total I need to loop through the item list and then add each item together?
        for (Item item : items) {
            total = total.add(item.getPrice());
//      the part before the dot decides which object does the adding
        }
        return total;
    }

    public List<Item> getItems() {
        return items;
    }

    //        try {
//        BigDecimal price = drink.getPrice();
//        System.out.println("Price: " + price);
//    } catch (IllegalStateException e) {
//        System.out.println("Sorry, that drink size isn't valid. Please pick small, medium, or large.");
//    }
}
