package com.pluralsight;

import java.math.BigDecimal;

public class Drink extends Item{
    private Menu size;

    public Drink(String name, Menu size) {
        super(name);
        this.size = size;
    }

    public BigDecimal getCost () {
        if (size == Menu.LARGE) {
            return new BigDecimal("3.00");
        }else if (size == Menu.MEDIUM) {
            return new BigDecimal("2.50");
        } else {
             return new BigDecimal("2.00");
        }
    }

    @Override
    public String toString() {
        return getName() + " "  + getCost();
    }
}
