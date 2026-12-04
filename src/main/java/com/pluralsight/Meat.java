package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class Meat extends Topping{

    //changes topping name from "(name)" to "Remove (name)" and back
    //uses final List to change name back and forth
    @Override
    public boolean replaceTopping(String topping) {
        int index = meats.indexOf(topping);
        if (topping.contains("Remove")) {
            meats.set(index, meatsList.get(index));
            return true;
        } else {
            meats.set(index, "Remove " + meatsList.get(index));
            return false;
        }
    }

    //returns the modifiable List of Topping options
    @Override
    public List<String> getOptions() {
        return meats;
    }

    //Topping description
    @Override
    public String toString() {
        return "Meat";
    }

    //Topping cost, dependent on pizza size and if extra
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
