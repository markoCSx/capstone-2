package com.pluralsight;

import java.math.BigDecimal;

public class GarlicKnot extends Item{
    private final int amount = 4;

    public GarlicKnot() {
        super("Garlic Knots");
    }

    @Override
    public BigDecimal getCost() {
        return new BigDecimal("1.50");
    }

    @Override
    public String toString() {
        return "(" + this.amount + ") " + super.getName() + String.format("%24s ", getCost());
    }
}
