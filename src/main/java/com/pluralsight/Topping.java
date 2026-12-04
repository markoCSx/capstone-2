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
        side = new ArrayList<>(sideList);
    }

    //Forces the subclasses to get their mutable Topping List
    public abstract List<String> getOptions ();


    public String getName() {
        return this.name;
    }

    public boolean getExtra () {
        return this.extra;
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
