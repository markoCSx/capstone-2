package com.pluralsight;

import java.util.List;

public class Meat extends Topping{
    public static List<String> meats = List.of("Pepperoni",
            "Sausage",
            "Ham",
            "Bacon",
            "Chicken",
            "Meatball");

    public Meat() {
        super.setType("Meat");
    }

    @Override
    public List<String> getOptions() {
        return meats;
    }
}
