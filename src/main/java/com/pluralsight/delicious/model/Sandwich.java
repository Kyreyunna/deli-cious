package com.pluralsight.delicious.model;

import java.math.BigDecimal;
import java.util.List;

public class Sandwich extends Item{
    private String bread;
    private int size;
    private List<Topping>toppings;
    private boolean toasted;

    public Sandwich(String bread, int size){
        this.bread=bread;
        this.size=size;
    }

    public void addTopping(Topping topping){
        toppings.add(topping);
    }

    public String getBread() {
        return bread;
    }

    public void setBread(String bread) {
        this.bread = bread;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public List<Topping> getToppings() {
//  loops over its toppings list adding each topping's name.
        return toppings;
    }

    public void setToppings(List<Topping> toppings) {
        this.toppings = toppings;
    }

    public boolean isToasted() {
        return toasted;
    }

    public void setToasted(boolean toasted) {
        this.toasted = toasted;
    }

    @Override
    public BigDecimal getPrice() {
        //depends on size and toppings
        return switch (size){
            case 4 -> new BigDecimal("5.50");
            case 8 -> new BigDecimal("7.00");
            case 12 -> new BigDecimal("8.50");
            // can't happen if the UI only passes 4, 8 or 12; fail loudly so a bug doesn't give a wrong price
            default -> throw new IllegalStateException("Invalid: "+ size + "Please enter a size");
        };
    }

    @Override
    public String getDescription() {
        String text = size + " inch" + bread + " sandwich";
        if (toasted) {
            text += " (toasted)";
        }
        return text;
    }
}
