package com.pluralsight;

import java.math.BigDecimal;
import java.util.List;

public abstract class Topping{
    private String name;
    private boolean extra;

    public  Topping() {}

    public abstract List<String> getOptions ();

    public String getName() {
        return this.name;
    }

    public boolean getExtra () {
        return extra;
    }

    @Override
    public abstract String toString();

    public abstract boolean replaceTopping(String topping);

    public abstract BigDecimal getCost(String pizzaDiameter);

    public void setName(String name) {
        this.name = name;
    }

    public void setExtra(int extra) {
        if (extra == 1) {
            this.extra = true;
        }
    }

}
