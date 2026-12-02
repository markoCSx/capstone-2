package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class Side extends Topping{
    public static List<String> sideList = List.of("Red Pepper",
            "Parmesan");

    public static List<String> side = new ArrayList<>(sideList);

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

    @Override
    public List<String> getOptions() {
        return side;
    }

    @Override
    public String toString() {
        return "Side";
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
