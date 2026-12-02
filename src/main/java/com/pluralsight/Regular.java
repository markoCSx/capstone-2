package com.pluralsight;

import java.math.BigDecimal;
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
        BigDecimal cost = BigDecimal.ZERO;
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
