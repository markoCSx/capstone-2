package com.pluralsight;

import java.util.ArrayList;
import java.util.List;

public class OrderScreen {
    private Order cart;
    private static List<String> orderScreenOptions;

    private static List<String> drinkScreenOptions;

    public OrderScreen () {
        this.cart = new Order();
        orderScreenOptions = List.of("1) Add Pizza",
                "2) Add Drink",
                "3) Add Garlic Knots",
                "4) Checkout",
                "0) Cancel Order");
        drinkScreenOptions = List.of("1) Pepsi",
                "2) Coca-Cola",
                "3) Dr Pepper" ,
                "4) Health Potion",
                "5) Mana Potion",
                "0) Cancel Drink");
    }

    public void orderScreenDisplay () {
        do {
            printOptions();
        } while (!selectOption(Util.userPrompt()).equals("0"));
    }

    private String selectOption (String option) {
        switch (option) {
            case "1" -> {}
            case "2" -> addDrink();
            case "3" -> {}
            case "4" -> {}
            default -> {
                return option;
            }
        }
        return option;
    }

    private void addDrink () {
        for (int i = 0; i < drinkScreenOptions.size(); i++) {
            System.out.println(drinkScreenOptions.get(i));
        }
    }

    private void printOptions () {
        for (int i = 0; i < orderScreenOptions.size(); i++) {
            System.out.println(orderScreenOptions.get(i));
        }
    }

    public void addOrderScreenOption (String option) {
        orderScreenOptions.add(option);
    }

    public void addDrinkScreenOption (String option) {
        drinkScreenOptions.add(option);
    }
}
