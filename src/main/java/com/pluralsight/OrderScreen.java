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
        options.put(Menu.SIZE, List.of("Large",
                "Medium",
                "Small"));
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
        String name = "";
        Menu size = Menu.DEFAULT;
        String sizeSelect = "";
        do {
            printOptions(Menu.DRINK);
            try {
                name = options.get(Menu.DRINK).get(Integer.parseInt(Util.userPrompt()) - 1);
            do {
                printOptions(Menu.SIZE);
                sizeSelect = Util.userPrompt();
                switch (sizeSelect) {
                    case "1" -> size = Menu.LARGE;
                    case "2" -> size = Menu.MEDIUM;
                    case "3" -> size = Menu.SMALL;
                    case "0" -> name = "";
                    default -> {
                        return;
                     }
                }
            } while (!sizeSelect.equals("0") && size == Menu.DEFAULT);
            }
            catch (RuntimeException e) {
                name = "";
                System.err.println("Invalid Option");
            }
        } while (name.isEmpty());
        cart.addItem(new Drink(name, size));
        cart.getBill();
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
