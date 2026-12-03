package com.pluralsight.delicious.model;

import java.math.BigDecimal;
import java.util.List;

public interface Topping {
    //any field you put in an interface is automatically treated as a shared constant (public static final).
      BigDecimal price = BigDecimal.valueOf(0);
      String regularToppings = "";
//    private String meat;
//    private String cheese;
//    private String premiumMeat;
//    private String premiumCheese;
//      String sauce="";
//      String side="";

     void addPrice(String topping);// implicitly public and abstract
}


