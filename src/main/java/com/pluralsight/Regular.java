package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class Regular extends Topping{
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

    public Regular() {
    }

    public boolean replaceTopping(String topping) {
        int index = regular.indexOf(topping);
        if (topping.contains("Remove")) {
            regular.set(index, regularList.get(index));
            return true;
        } else {
            regular.set(index, "Remove " + regularList.get(index));
            return false;
        }
    }

    @Override
    public List<String> getOptions() {
        return regular;
    }

    @Override
    public String toString() {
        return "Regular";
    }

    @Override
    public BigDecimal getCost(String pizzaDiameter) {
        BigDecimal cost = new BigDecimal("0.00");
        switch (pizzaDiameter) {
            case "8\"" -> {
                cost = cost.add(BigDecimal.ZERO);
                if (super.getExtra()) {
                    cost = cost.add(BigDecimal.ZERO);
                }
            }
            case "12\"" -> {
                cost = cost.add(BigDecimal.ZERO);
                if (super.getExtra()) {
                    cost = cost.add(BigDecimal.ZERO);
                }
            }
            case "16\"" -> {
                cost = cost.add(BigDecimal.ZERO);
                if (super.getExtra()) {
                    cost = cost.add(BigDecimal.ZERO);
                }
            }
        }
        return cost;
    }
}
