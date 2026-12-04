package org.example;

import java.math.BigDecimal;
//Parent class that allows all products to share common properties
public abstract class Product implements Priceable{

    private String name;

    public Product(String name) {
    this.name = name;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    //Require each child class to provide it own pricing logic
    @Override
    public abstract BigDecimal getPrice();
}
