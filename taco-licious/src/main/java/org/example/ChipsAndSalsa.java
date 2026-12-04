package org.example;

import java.math.BigDecimal;
public class ChipsAndSalsa extends Product {

    public  ChipsAndSalsa(String salsa) {
        //pass the product name and selected salsa to the parent constructor
        super("Chips and Salsa - " + salsa);
    }

    @Override
    public BigDecimal getPrice() {
        return new BigDecimal("1.50");
    }
}
