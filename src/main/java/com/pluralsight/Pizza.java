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

    public BigDecimal pizzaSizeCost() {
        BigDecimal totalCost = BigDecimal.ZERO;
        switch (pizzaDiameter) {
            case "8\"" -> totalCost = totalCost.add(new BigDecimal("8.50"));
            case "12\"" -> totalCost = totalCost.add(new BigDecimal("12.00"));
            case "16\"" -> totalCost = totalCost.add(new BigDecimal("16.50"));
        }
        return totalCost;
    }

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
        String pizzaFormat = String.format("%s %s %s %s",this.pizzaDiameter, this.crust, this.sauce, super.getName());
        String pizza = String.format("%-40s %s", pizzaFormat, pizzaSizeCost());
        for (Topping currentTopping : toppings) {
            if (currentTopping instanceof Meat) {
                if (counter == 0) {
                    pizza += String.format("\n%10s Topping(s)", currentTopping);
                    counter ++;
                }
                pizza += String.format("\n%20s %20s %s", currentTopping.getName(), " ", currentTopping.getCost(this.pizzaDiameter));
            }
        }
        counter = 0;
        for (Topping currentTopping : toppings) {
            if (currentTopping instanceof Cheese) {
                if (counter == 0) {
                    pizza += String.format("\n%10s Topping(s)", currentTopping);
                    counter ++;
                }
                pizza += String.format("\n%20s %20s %s", currentTopping.getName(), " ", currentTopping.getCost(this.pizzaDiameter));
            }
        }
        counter = 0;
        for (Topping currentTopping : toppings) {
            if (currentTopping instanceof Regular) {
                if (counter == 0) {
                    pizza += String.format("\n%10s Topping(s)", currentTopping);
                    counter ++;
                }
                pizza += String.format("\n%20s %20s %s", currentTopping.getName(), " ", currentTopping.getCost(this.pizzaDiameter));
            }
        }
        counter = 0;
        for (Topping currentTopping : toppings) {
            if (currentTopping instanceof Side) {
                if (counter == 0) {
                    pizza += String.format("\n%10s Topping(s)", currentTopping);
                    counter ++;
                }
                pizza += String.format("\n%20s %20s %s", currentTopping.getName(), " ", currentTopping.getCost(this.pizzaDiameter));
            }
        }
        pizza +=  String.format("\n%41s%s", " ", getCost());
        return pizza;
    }
}
