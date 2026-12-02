package com.pluralsight;

import java.math.BigDecimal;
import java.util.List;

public class Cheese extends Topping {
    public static List<String> cheeses = List.of("Mozzarella",
            "Parmesan",
            "Ricotta",
            "Goat Cheese",
            "Feta");


    @Override
    public List<String> getOptions() {
        return cheeses;
    }

    @Override
    public String toString() {
        return "Cheese";
    }

    @Override
    public BigDecimal getCost() {
        return null;
    }
}