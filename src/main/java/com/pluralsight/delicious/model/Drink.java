package com.pluralsight.delicious.model;

import java.math.BigDecimal;

public class Drink extends Item {

    private String size;
    private String flavor;

    public Drink(String size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }//cm

    @Override
    public BigDecimal getPrice() {
        //the price depends on the size so we don't need a price field because it's derived from size.
        switch
        (size.toLowerCase()) {
            case "small" -> {
                return new BigDecimal("2.00");
            }
            case "medium" -> {
                return new BigDecimal("2.50");
            }

            case "large" -> {
                return new BigDecimal("3.00");
            }
            default ->
                    //if the object (drink) is in a state where this operation doesn't make sense.
                throw new IllegalStateException("Unknown drink size: "+size);


        }
    }

    @Override
    public String getDescription() {
        return "Drink: " + size + flavor;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getFlavor() {
        return flavor;
    }

    public void setFlavor(String flavor) {
        this.flavor = flavor;
    }
}
