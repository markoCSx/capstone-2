package com.pluralsight;

import java.util.HashMap;
import java.util.List;

public class OrderScreen {
    private Order cart;

    public OrderScreen () {
        this.cart = new Order();
    }

    public void orderScreenDisplay () {
        String optionSelect = "";
        do {
            System.out.println(Messages.ORDER_SCREEN_OPTIONS);
            optionSelect = Util.userPrompt();
            switch (optionSelect) {
                case "1" -> {
                }
                case "2" -> addDrink();
                case "3" -> {
                }
                case "4" -> {
                }
                default -> {
                    break;
                }
            }
        } while (!optionSelect.equals("0"));
    }

    private void addDrink () {
        String name = "";
        Size size = Size.DEFAULT;
        do {
            do {
                System.out.println(Messages.DRINK_SCREEN_OPTIONS);
                Util.optionSelect = Util.userPrompt();
                switch (Util.optionSelect) {
                    case "1" -> name = "Pepsi";
                    case "2" -> name = "Coca-Cola";
                    case "3" -> name = "Dr Pepper";
                    case "4" -> name = "Health Potion";
                    case "5" -> name = "Mana Potion";
                    case "0" -> {
                        return;
                    }
                    default -> {
                        return;
                    }
                }
            } while (name.isEmpty());
            do {
                System.out.println(Messages.DRINK_SIZES_SCREEN_OPTIONS);
                Util.optionSelect = Util.userPrompt();
                switch (Util.optionSelect) {
                    case "1" -> size = Size.LARGE;
                    case "2" -> size = Size.MEDIUM;
                    case "3" -> size = Size.SMALL;
                    case "0" -> name = "";
                    default -> {
                        return;
                     }
                }
            } while (!Util.optionSelect.equals("0") && size == Size.DEFAULT);
        } while (name.isEmpty());
        cart.addItem(new Drink(name, size));
        cart.getBill();
    }
}
