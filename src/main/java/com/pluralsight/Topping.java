package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public abstract class Topping{
    private String name;
    private boolean extra;

    //region Topping Lists immutable and mutable
    public static List<String> meatsList = List.of("Pepperoni",
            "Sausage",
            "Ham",
            "Bacon",
            "Chicken",
            "Meatball");
    public static List<String> meats = new ArrayList<>(meatsList);
    public static List<String> cheesesList = List.of("Mozzarella",
            "Parmesan",
            "Ricotta",
            "Goat Cheese",
            "Feta");
    public static List<String> cheeses = new ArrayList<>(cheesesList);
    public static List<String> regularList = List.of("Onions",
            "Mushrooms",
            "Bell peppers",
            "Olives",
            "Tomatoes",
            "Spinach",
            "Basil",
            "Pineapple",
            "Anchovies");
    public static List<String> regular = new ArrayList<>(regularList);
    public static List<String> sideList = List.of("Red Pepper",
            "Parmesan");
    public static List<String> side = new ArrayList<>(sideList);
    //endregion

    //resets the mutable Lists with the immutable version
    public static void resetToppingLists(){
        meats = new ArrayList<>(meatsList);
        cheeses = new ArrayList<>(cheesesList);
        regular = new ArrayList<>(regularList);
        side = new ArrayList<>(sideList);
    }

    //Forces the subclasses to get their mutable Topping List
    public abstract List<String> getOptions ();

    //returns Topping name
    public String getName() {
        return this.name;
    }

    //returns if the Topping is extra or not
    public boolean getExtra () {
        return this.extra;
    }

    //Forces subclasses to have a description
    @Override
    public abstract String toString();

    //Forces subclasses to have a replace topping method
    public abstract boolean replaceTopping(String topping);

    //Forces subclasses to have a get cost method
    public abstract BigDecimal getCost(String pizzaDiameter);

    //To be able to change the Topping name and therefore how it's presented in the mutable List
    public void setName(String name) {
        this.name = name;
    }

    //to set if there's extra of the Topping
    public void setExtra(int extra) {
        if (extra == 1) {
            this.extra = true;
        }
    }

}
