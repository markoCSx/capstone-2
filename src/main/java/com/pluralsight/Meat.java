package com.pluralsight;

import java.math.BigDecimal;
import java.util.List;

public class Meat extends Topping{
    public static List<String> meats = List.of("Pepperoni",
            "Sausage",
            "Ham",
            "Bacon",
            "Chicken",
            "Meatball");


    @Override
    public List<String> getOptions() {
        return meats;
    }

    @Override
    public String toString() {
        return "Meat";
    }

    @Override
    public BigDecimal getCost() {
        return null;
    }
}
