package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Pizza extends Item{
    int pizzaDiameter;
    String crust;
    ArrayList<Topping> toppings;
    String sauce;

    public Pizza(String name, Size size, String crust, ArrayList<Topping> toppings, String sauce) {
        super(name);
        if (size == Size.SMALL) {
            this.pizzaDiameter = 8;
        } else if (size == Size.MEDIUM) {
            this.pizzaDiameter = 12;
        } else {
            this.pizzaDiameter = 16;
        }
        this.crust = crust;
        this.toppings = toppings;
        this.sauce = sauce;
    }

    @Override
    public BigDecimal getCost() {
        BigDecimal totalCost = BigDecimal.ZERO;
        BigDecimal meatCost = BigDecimal.ZERO;
        BigDecimal cheeseCost = BigDecimal.ZERO;
        BigDecimal extraMeat = BigDecimal.ZERO;
        BigDecimal extraCheese = BigDecimal.ZERO;
        if (pizzaDiameter == 8) {
            totalCost = totalCost.add(new BigDecimal("8.50"));
            meatCost = new BigDecimal("1.00");
            cheeseCost = new BigDecimal("0.75");
            extraMeat = new BigDecimal("0.50");
            extraCheese = new BigDecimal("0.30");
        } else if (pizzaDiameter == 12) {
            totalCost = totalCost.add(new BigDecimal("12.00"));
            meatCost = new BigDecimal("2.00");
            cheeseCost = new BigDecimal("1.50");
            extraMeat = new BigDecimal("1.00");
            extraCheese = new BigDecimal("0.60");
        } else {
            totalCost = totalCost.add(new BigDecimal("16.50"));
            meatCost = new BigDecimal("3.00");
            cheeseCost = new BigDecimal("2.25");
            extraMeat = new BigDecimal("1.50");
            extraCheese = new BigDecimal("0.90");
        }
        for (Topping currentTopping : toppings) {
            if (currentTopping.toString().equals("Meat")) {
                totalCost = totalCost.add(meatCost);
                if (currentTopping.getExtra()) {
                    totalCost = totalCost.add(extraMeat);
                }
            }
            if (currentTopping.toString().equals("Cheese")) {
                totalCost = totalCost.add(cheeseCost);
                if (currentTopping.getExtra()) {
                    totalCost = totalCost.add(extraCheese);
                }
            }
        }
        return totalCost;
    }

    @Override
    public String toString() {
        return "Pizza";
    }
}
