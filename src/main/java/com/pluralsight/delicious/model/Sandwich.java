package com.pluralsight.delicious.model;

import java.math.BigDecimal;
import java.util.List;

public class Sandwich extends Item{
    private String bread;
    private String size;
    private List<Topping>toppings;
    private boolean toasted;

    public String getBread() {
        return bread;
    }

    public void setBread(String bread) {
        this.bread = bread;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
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
        return null;
    }

    @Override
    public String getDescription() {
        return "";
    }
}
