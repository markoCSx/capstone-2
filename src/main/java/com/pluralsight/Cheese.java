package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class Cheese extends Topping {

    //changes topping name from "(name)" to "Remove (name)" and back
    //uses final List to change name back and forth
    @Override
    public boolean replaceTopping(String topping) {
        int index = cheeses.indexOf(topping);
        if (topping.contains("Remove")) {
            cheeses.set(index, cheesesList.get(index));
            return true;
        } else {
            cheeses.set(index, "Remove " + cheesesList.get(index));
            return false;
        }
    }

    //returns the modifiable List of Topping options
    @Override
    public List<String> getOptions() {
        return cheeses;
    }

    //Topping description
    @Override
    public String toString() {
        return "Cheese";
    }

    //Topping cost, dependent on pizza size and if extra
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