package com.pluralsight;

import java.math.BigDecimal;

public class Drink extends Item{
    private Size size;

    public Drink(String name, Size size) {
        super(name);
        this.size = size;
    }

    //drink cost depending on size
    @Override
    public BigDecimal getCost () {
        if (size == Size.LARGE) {
            return new BigDecimal("3.00");
        }else if (size == Size.MEDIUM) {
            return new BigDecimal("2.50");
        } else {
             return new BigDecimal("2.00");
        }
    }

    //drink description
    @Override
    public String toString() {
        return "(" + String.format("%s", size).charAt(0) + ") " + getName() + String.format("%27s ", getCost());
    }
}
