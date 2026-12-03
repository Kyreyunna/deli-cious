package com.pluralsight.delicious.model;

import java.math.BigDecimal;

public class Order {

    private Drink addDrink;
    private Chips addChips;
    private Sandwich addSandwich;

    public Order(Drink addDrink, Chips addChips, Sandwich addSandwich) {
        this.addDrink = addDrink;
        this.addChips = addChips;
        this.addSandwich = addSandwich;
    }

    public Drink getAddDrink() {
        return addDrink;
    }

    public void setAddDrink(Drink addDrink) {
        this.addDrink = addDrink;
    }

    public Chips getAddChips() {
        return addChips;
    }

    public void setAddChips(Chips addChips) {
        this.addChips = addChips;
    }

    public Sandwich getAddSandwich() {
        return addSandwich;
    }

    public void setAddSandwich(Sandwich addSandwich) {
        this.addSandwich = addSandwich;
    }

    //    try {
//        BigDecimal price = drink.getPrice();
//        System.out.println("Price: " + price);
//    } catch (IllegalStateException e) {
//        System.out.println("Sorry, that drink size isn't valid. Please pick small, medium, or large.");
//    }
}
