package com.pluralsight;

import java.math.BigDecimal;

public abstract class Item {
    //Every Item needs a name
    private String name;

    //Protected to disable creation of parent class Item
    protected Item (String name) {
        this.name = name;
    }

    //Forces subclasses to return a cost
    public abstract BigDecimal getCost ();

    //Allows subclasses to retrieve their name
    public String getName () {
        return name;
    }

    //Forces subclasses to return a description of what they are
    @Override
    public abstract String toString();
}
