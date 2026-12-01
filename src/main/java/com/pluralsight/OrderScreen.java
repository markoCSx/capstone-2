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
                case "1" -> addPizza();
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
        int screen = 1;
        int numOptionSelection = 0;
        String optionSelection = "";
        Size size = Size.DEFAULT;
        String crust = "";
        ArrayList<Topping> toppings = new ArrayList<>();
        String sauce;
        do {
            switch (screen) {
                case 1 -> {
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
                    if (!size.equals(Size.DEFAULT)) {
                        screen ++;
                    }
                }
                case 2 -> {
                    optionSelection = Util.userPrompt(Messages.PIZZA_CRUST_SCREEN_OPTIONS);
                    switch (optionSelection) {
                        case "1" -> crust = "Thin";
                        case "2" -> crust = "Regular";
                        case "3" -> crust = "Thick";
                        case "4" -> crust = "Cauliflower";
                        case "0" -> {
                            screen --;
                        }
                        default -> {
                            break;
                        }
                    }
                    if (!crust.isEmpty()) {
                        screen ++;
                    }
                }
                case 3 -> {
                    numOptionSelection = Util.userPromptTopping(Messages.MEAT_SCREEN_OPTIONS);
                    if (numOptionSelection == 1) {
                        Topping newTopping = new Meat();
                        newTopping = addTopping(newTopping);
                        if (newTopping != null){
                            toppings.add(newTopping);
                        }
                    } else if (numOptionSelection == 0) {
                        screen ++;
                    }
                }
            }
        } while (screen != 6);

    }

    public Topping addTopping (Topping topping) {
        int numOptionSelection = -1;
        int extra = -1;
        numOptionSelection = Util.userPromptInt(Messages.TOPPING_SCREEN_OPTIONS(topping.getOptions()));
        if (numOptionSelection == 0) {
            return null;
        }
        try {
            topping.setName(topping.getOptions().get(numOptionSelection - 1));
            if (!topping.getType().equals("Regular")) {
                do {
                    extra = Util.userPromptExtra(Messages.EXTRA_SCREEN_OPTIONS);
                    topping.setExtra(extra);
                } while (extra == -1);
            }
        } catch (Exception e) {
            System.err.println("Invalid Entry");
            return null;
        }
        return topping;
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
