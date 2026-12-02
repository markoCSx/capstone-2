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
    public BigDecimal getCost(String pizzaDiameter) {
        BigDecimal cost = BigDecimal.ZERO;
        switch (pizzaDiameter) {
            case "8\"" -> {
                cost = cost.add(new BigDecimal("0.75"));
                if (super.getExtra()) {
                    cost = cost.add(new BigDecimal("0.30"));
                }
            }
            case "12\"" -> {
                cost = cost.add(new BigDecimal("1.50"));
                if (super.getExtra()) {
                    cost = cost.add(new BigDecimal("0.60"));
                }
            }
            case "16\"" -> {
                cost = cost.add(new BigDecimal("2.25"));
                if (super.getExtra()) {
                    cost = cost.add(new BigDecimal("0.90"));
                }
            }
        }
        return cost;
    }
}