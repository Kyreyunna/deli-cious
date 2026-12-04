package com.pluralsight.delicious.model;

import java.math.BigDecimal;

public abstract class Item {
    public Drink drink;
    public Chips chips;
    public Sandwich sandwich;
//    private final BigDecimal price;
//
//    public Item(BigDecimal price) {
//        this.price = price;
//    }
    //if I wanted to use final for the chips price I had to make item abstract so that each item can show its own price, and each item prices itself differently
// if item has no body, it doesn't need to make up a price that will be ignored when the actual price of the item is stated?
    public abstract BigDecimal getPrice();


}
