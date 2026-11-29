package com.pluralsight;

import java.util.HashMap;
import java.util.List;

public class OrderScreen {
    private Order cart;
    private static HashMap<Menu, List<String>> options = new HashMap<>();

    public OrderScreen () {
        this.cart = new Order();
        options.put(Menu.ORDER, List.of("Add Pizza",
                "Add Drink",
                "Add Garlic Knots",
                "Checkout"));
        options.put(Menu.DRINK, List.of("Pepsi",
                "Coca-Cola",
                "Dr Pepper" ,
                "Health Potion",
                "Mana Potion"));
    }

    public void orderScreenDisplay () {
        do {
            printOptions(Menu.ORDER);
        } while (!orderScreenOptionSelect(Util.userPrompt()).equals("0"));
    }
    private String orderScreenOptionSelect (String option) {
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
        do {
            printOptions(Menu.DRINK);
        } while (!Util.userPrompt().equals("0"));
    }
    private String drinkOptionSelect (String option) {
        try {
            //CART
        }
        catch (RuntimeException e) {
            System.err.println("Invalid Choice");
        }
        return option;
    }

    private void printOptions (Menu name) {
        for (int i = 0; i < options.get(name).size(); i++) {
            System.out.println((i + 1) + ") " + options.get(name).get(i));
        }
        System.out.println("0) Cancel " + name);
    }

    public void addOrderScreenOption (String option) {
        options.get(Menu.ORDER).add(option);
    }

    public void addDrinkScreenOption (String option) {
        options.get(Menu.DRINK).add(option);
    }
}
