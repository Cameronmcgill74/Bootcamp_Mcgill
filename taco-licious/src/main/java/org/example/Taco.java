package org.example;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Taco extends Product{
    private TacoSize size;
    private ShellType shell;
    private boolean covered;
    private List<Topping> toppings;

    public Taco( TacoSize size, ShellType shell, boolean covered) {
        super("Taco");
        this.size = size;
        this.shell = shell;
        this.covered = covered;
        this.toppings = new ArrayList<>();
    }

    public TacoSize getSize() {
        return size;
    }

    public void setSize(TacoSize size) {
        this.size = size;
    }

    public ShellType getShell() {
        return shell;
    }

    public void setShell(ShellType shell) {
        this.shell = shell;
    }

    public boolean isCovered() {
        return covered;
    }

    public void setCovered(boolean covered) {
        this.covered = covered;
    }

    public List<Topping> getToppings() {
        return toppings;
    }

    public void setToppings(List<Topping> toppings) {
        this.toppings = toppings;
    }
    public  void addTopping(Topping topping) {
        toppings.add(topping);
    }

    @Override
    public BigDecimal getPrice() {
        BigDecimal price = BigDecimal.ZERO;

        switch (size) {
            case SINGLE:
                price = new BigDecimal("3.50");
                break;
            case THREE_TACO:
                price = new BigDecimal("5.00");
                break;
            case BURRITO:
                price = new BigDecimal("8.50");
                break;
        }
        for(Topping topping : toppings) {
            price = price.add(topping.getPrice(size));
        }
        return price;
    }
    @Override
    public String getName(){
        String description = size + " - " + shell;
        for (Topping topping : toppings) {
            description += "\n - " + topping.getName();

            if (topping.isExtra()) {
                description += " (Extra)";
            }
        }
        if (covered) {
            description += "\n - Covered in salsa and queso";
        }
        return description;
    }
}
