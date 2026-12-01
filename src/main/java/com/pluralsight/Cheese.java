package com.pluralsight;

import java.util.List;

public class Cheese extends Topping {
    public static List<String> cheeses = List.of("Mozzarella",
            "Parmesan",
            "Ricotta",
            "Goat Cheese",
            "Feta");


    public Cheese() {
        super.setType("Cheese");
    }

    @Override
    public List<String> getOptions() {
        return cheeses;
    }
}