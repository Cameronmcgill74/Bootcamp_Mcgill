package org.example;

import java.math.BigDecimal;

public class Topping {
    private String name;
    private ToppingType type;
    private boolean extra;

    public Topping(String name, ToppingType type, boolean extra) {
        this.name = name;
        this.type = type;
        this.extra = extra;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ToppingType getType() {
        return type;
    }

    public void setType(ToppingType type) {
        this.type = type;
    }

    public boolean isExtra() {
        return extra;
    }

    public void setExtra(boolean extra) {
        this.extra = extra;
    }
    //Calculate the topping price based on taco size,
    //Topping type, and whether extra was selected
    public BigDecimal getPrice(TacoSize size) {
        BigDecimal price = BigDecimal.ZERO;
        int multiplier = 1;
        //Determine the price multiplier based on taco size
        switch (size) {
            case SINGLE:
                multiplier = 1;
                break;
            case THREE_TACO:
                multiplier = 2;
                break;
            case BURRITO:
                multiplier = 3;
                break;
        }
        if (type == ToppingType.MEAT) {
            price = new BigDecimal("1.00");

            if (extra) {
                price = price.add(new BigDecimal("0.50"));
            }
        } else if (type == ToppingType.CHEESE) {
            price = new BigDecimal("0.75");

            if (extra) {
                price = price.add(new BigDecimal("0.30"));
            }
        }
        //Multiply the topping price by the size multiplier
     price = price.multiply(BigDecimal.valueOf(multiplier));
        return price;
    }
}
