package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Pizza extends Item{
    String pizzaDiameter;
    String crust;
    ArrayList<Topping> toppings;
    String sauce;

    public Pizza(String name, Size size, String crust, ArrayList<Topping> toppings, String sauce) {
        super(name);
        if (size == Size.SMALL) {
            this.pizzaDiameter = "8\"";
        } else if (size == Size.MEDIUM) {
            this.pizzaDiameter = "12\"";
        } else {
            this.pizzaDiameter = "16\"";
        }
        this.crust = crust;
        this.toppings = toppings;
        this.sauce = sauce;
    }

    //gets price of pizza based on size alone
    public BigDecimal pizzaSizeCost() {
        BigDecimal totalCost = BigDecimal.ZERO;
        switch (pizzaDiameter) {
            case "8\"" -> totalCost = totalCost.add(new BigDecimal("8.50"));
            case "12\"" -> totalCost = totalCost.add(new BigDecimal("12.00"));
            case "16\"" -> totalCost = totalCost.add(new BigDecimal("16.50"));
        }
        return totalCost;
    }

    //gets price of total pizza using pizzaSizeCost and each individual toppings getCost
    @Override
    public BigDecimal getCost() {
        BigDecimal totalCost = BigDecimal.ZERO;
        totalCost = totalCost.add(pizzaSizeCost());
        for (Topping currentTopping : toppings) {
            totalCost = totalCost.add(currentTopping.getCost(this.pizzaDiameter));
        }
        return totalCost;
    }


    @Override
    public String toString() {
        int counter = 0;
        String pizzaFormat = String.format("(%s) %s %s %s",this.pizzaDiameter, this.crust, this.sauce, super.getName());
        String pizza = String.format("%-35s %s", pizzaFormat, getCost());
        boolean meat = false;
        boolean cheese = false;
        boolean regular = false;
        boolean side = false;
        String meatTopping = "";
        String cheeseTopping = "";
        String regularTopping = "";
        String sideTopping = "";
        for (Topping currentTopping : toppings) {
            if (currentTopping instanceof Meat) {
                if (!meat) {
                    meatTopping += String.format("\n%10s Topping(s)", currentTopping);
                    meat = true;
                }
                meatTopping += String.format("\n%20s %15s %s", currentTopping.getName(), " ", currentTopping.getCost(this.pizzaDiameter));
            }
            if (currentTopping instanceof Cheese) {
                if (!cheese) {
                    cheeseTopping += String.format("\n%10s Topping(s)", currentTopping);
                    cheese = true;
                }
                cheeseTopping += String.format("\n%20s %15s %s", currentTopping.getName(), " ", currentTopping.getCost(this.pizzaDiameter));
            }
            if (currentTopping instanceof Regular) {
                if (!regular) {
                    regularTopping += String.format("\n%10s Topping(s)", currentTopping);
                    regular = true;
                }
                regularTopping += String.format("\n%20s %15s %s", currentTopping.getName(), " ", currentTopping.getCost(this.pizzaDiameter));
            }
            if (currentTopping instanceof Side) {
                if (!side) {
                    sideTopping += String.format("\n%10s", "Seasoning(s)");
                    side = true;
                }
                sideTopping += String.format("\n%20s %15s %s", currentTopping.getName(), " ", currentTopping.getCost(this.pizzaDiameter));
            }
        }
        return String.format("%-35s %s", pizzaFormat, getCost()) + meatTopping + cheeseTopping + regularTopping + sideTopping;
    }
}
