package com.pluralsight;

import java.util.ArrayList;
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
            optionSelect = Util.userPrompt(Messages.ORDER_SCREEN_OPTIONS);
            switch (optionSelect) {
                case "1" -> {
                }
                case "2" -> addDrink();
                case "3" -> addGarlicKnots();
                case "4" -> {
                }
                default -> {
                    break;
                }
            }
        } while (!optionSelect.equals("0"));
    }

    private void addDrink () {
        String optionSelection = "";
        String name = "";
        Size size = Size.DEFAULT;
        do {
            do {
                optionSelection = Util.userPrompt(Messages.DRINK_SCREEN_OPTIONS);
                switch (optionSelection) {
                    case "1" -> name = "Pepsi";
                    case "2" -> name = "Coca-Cola";
                    case "3" -> name = "Dr Pepper";
                    case "4" -> name = "Health Potion";
                    case "5" -> name = "Mana Potion";
                    case "0" -> {
                        return;
                    }
                    default -> {
                        break;
                    }
                }
            } while (name.isEmpty());
            do {
                optionSelection = Util.userPrompt(Messages.DRINK_SIZES_SCREEN_OPTIONS);
                switch (optionSelection) {
                    case "3" -> size = Size.SMALL;
                    case "2" -> size = Size.MEDIUM;
                    case "1" -> size = Size.LARGE;
                    case "0" -> name = "";
                    default -> {
                        break;
                     }
                }
            } while (!optionSelection.equals("0") && size == Size.DEFAULT);
        } while (name.isEmpty());
        Drink drink = new Drink(name, size);
        confirmItem(drink);
    }

    public void addGarlicKnots () {
        GarlicKnot garlicKnot = new GarlicKnot();
        confirmItem(garlicKnot);
    }

    public void addPizza () {
        String optionSelection = "";
        Size size = Size.DEFAULT;
        String crust = "";
        ArrayList<Topping> toppings = new ArrayList<>();
        String sauce;
        do {
            optionSelection = Util.userPrompt(Messages.PIZZA_SIZE_SCREEN_OPTIONS);
            switch (optionSelection) {
                case "1" -> size = Size.SMALL;
                case "2" -> size = Size.MEDIUM;
                case "3" -> size = Size.LARGE;
                case "0" -> {
                    return;
                }
                default -> {
                    break;
                }
            }
        } while (size == Size.DEFAULT);
        do {
            optionSelection = Util.userPrompt(Messages.PIZZA_CRUST_SCREEN_OPTIONS);
            switch (optionSelection) {
                case "1" -> crust = "Thin";
                case "2" -> crust = "Regular";
                case "3" -> crust = "Thick";
                case "4" -> crust = "Cauliflower";
                case "0" -> {
                    size = Size.DEFAULT;
                    break;
                }
                default -> {
                    break;
                }
            }
        } while (crust.isEmpty());

    }

    public void confirmItem (Item item) {
        String optionSelection = "";
        do {
            optionSelection = Util.userPrompt(Messages.CONFIRM_ITEM(item));
            if (optionSelection.equalsIgnoreCase("y")) {
                cart.addItem(item);
            }
        } while (!optionSelection.equalsIgnoreCase("y") && !optionSelection.equalsIgnoreCase("n"));
    }
}
