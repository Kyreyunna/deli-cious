package com.pluralsight.delicious.model;

import java.math.BigDecimal;

public interface Topping {
    //meat cost depends on sandwich size and if user wants extra
//    //any field you put in an interface is automatically treated as a shared constant (public static final).
//      BigDecimal price = BigDecimal.valueOf(0);
//      String regularToppings = "";
//
/// /      String sauce="";
/// /      String side="";
///
/// @return

BigDecimal addPrice(String topping);// implicitly public and abstract
}



