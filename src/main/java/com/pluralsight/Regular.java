package com.pluralsight;

import java.util.List;

public class Regular extends Topping{
    public static List<String> regular = List.of("Onions",
            "Mushrooms",
            "Bell peppers",
            "Olives",
            "Tomatoes",
            "Spinach",
            "Basil",
            "Pineapple",
            "Anchovies");

    public Regular() {
        super.setType("Regular");
    }

    @Override
    public List<String> getOptions() {
        return regular;
    }
}
