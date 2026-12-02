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
    public BigDecimal getCost(String pizzaDiameter) {
        BigDecimal cost = BigDecimal.ZERO;
        switch (pizzaDiameter) {
            case "8\"" -> {
                cost = cost.add(new BigDecimal("1.00"));
                if (super.getExtra()) {
                    cost = cost.add(new BigDecimal("0.50"));
                }
            }
            case "12\"" -> {
                cost = cost.add(new BigDecimal("2.00"));
                if (super.getExtra()) {
                    cost = cost.add(new BigDecimal("1.00"));
                }
            }
            case "16\"" -> {
                cost = cost.add(new BigDecimal("3.00"));
                if (super.getExtra()) {
                    cost = cost.add(new BigDecimal("1.50"));
                }
            }
        }
        return cost;
    }
}
