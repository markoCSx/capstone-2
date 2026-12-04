package com.pluralsight;

import java.math.BigDecimal;

public class GarlicKnot extends Item{
    private final int amount = 4;

    //Constructed GarlicKnot always named "Garlic Knots"
    public GarlicKnot() {
        super("Garlic Knots");
    }

    //Hard coded cost
    @Override
    public BigDecimal getCost() {
        return new BigDecimal("1.50");
    }

    //GarlicKnot description
    @Override
    public String toString() {
        return "(" + this.amount + ") " + super.getName() + String.format("%24s ", getCost());
    }
}
