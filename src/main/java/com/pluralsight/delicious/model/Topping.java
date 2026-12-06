package com.pluralsight.delicious.model;

import java.math.BigDecimal;
//An interface lets them share a method without sharing a parent.
public interface Topping {
   String getName();
    //every topping has a name and a price given the size
BigDecimal getPrice(int size);// implicitly public and abstract
}



