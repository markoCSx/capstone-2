package com.pluralsight;

import java.math.BigDecimal;

public abstract class Item {
    private String name;

    public Item (String name) {
        this.name = name;
    }

    public abstract BigDecimal getCost ();

    public String getName () {
        return name;
    }

    @Override
    public abstract String toString();
}
