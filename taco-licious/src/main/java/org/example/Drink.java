package org.example;

import java.math.BigDecimal;
public class Drink extends Product {
    private DrinkSize size;

    public Drink(String name, DrinkSize size){
        super(name);
        this.size = size;
    }

    public DrinkSize getSize() {
        return size;
    }

    public void setSize(DrinkSize size) {
        this.size = size;
    }

    @Override
    public BigDecimal getPrice() {
        BigDecimal price = BigDecimal.ZERO;

        switch (size) {
            case SMALL:
                price = new BigDecimal("2.00");
                break;
            case MEDIUM:
                price = new BigDecimal("2.50");
                break;
            case LARGE:
                price = new BigDecimal("3.00");
                break;
        }
        return price;
    }
    @Override
    public String getName() {
        return size + "-" + super.getName();
    }
}
