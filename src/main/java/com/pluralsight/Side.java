package com.pluralsight;

import java.util.List;

public class Side extends Topping{
    public static List<String> side = List.of("Red Pepper",
            "Parmesan");

    public Side() {
        super.setType("Side");
    }

    @Override
    public List<String> getOptions() {
        return side;
    }
}
