package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class Side extends Topping{

    //changes topping name from "(name)" to "Remove (name)" and back
    //uses final List to change name back and forth
    @Override
    public boolean replaceTopping(String topping) {
        int index = side.indexOf(topping);
        if (topping.contains("Remove")) {
            side.set(index, sideList.get(index));
            return true;
        } else {
            side.set(index, "Remove " + sideList.get(index));
            return false;
        }
    }

    //returns the modifiable List of Topping options
    @Override
    public List<String> getOptions() {
        return side;
    }

    //Topping description
    @Override
    public String toString() {
        return "Side";
    }

    //Topping cost, dependent on pizza size and if extra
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
