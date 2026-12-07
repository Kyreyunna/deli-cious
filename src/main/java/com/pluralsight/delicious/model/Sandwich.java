package com.pluralsight.delicious.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Sandwich extends Item{
    private String bread;
    private int size;
    private List<Topping> toppings = new ArrayList<>();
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

    public int getSize() {
        return size;
    }

    public List<Topping> getToppings() {
//  loops over its toppings list adding each topping's name.
        return toppings;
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
        BigDecimal total = switch (size){
            case 4 -> new BigDecimal("5.50");
            case 8 -> new BigDecimal("7.00");
            case 12 -> new BigDecimal("8.50");
            // can't happen if the UI only passes 4, 8 or 12; fail loudly so a bug doesn't give a wrong price
            default -> throw new IllegalStateException("Invalid: "+ size + "Please enter a size");
        };
         for(Topping topping: toppings){
        total = total.add(topping.getPrice(size));
         }
         return total;
    }

    @Override
    public String getDescription() {
        String text = size + " inch" + bread + " sandwich";
        if (toasted) {
            //text+= is so that the sentence grows until it describes everything on the sandwich
            text += " (toasted)";
        }
        for(Topping topping: toppings){
           text += topping.getName();
        }
        return text;
    }
}
