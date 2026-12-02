package com.pluralsight;

import java.math.BigDecimal;
import java.util.List;

public class Side extends Topping{
    public static List<String> side = List.of("Red Pepper",
            "Parmesan");

    @Override
    public List<String> getOptions() {
        return side;
    }

    @Override
    public String toString() {
        return "Side";
    }

    @Override
    public BigDecimal getCost() {
        return null;
    }


}
