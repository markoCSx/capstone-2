package com.pluralsight;

import java.util.ArrayList;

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
        Util.screen = 1;
        boolean pizza = false;
        int numOptionSelection = 0;
        String optionSelection = "";
        String name = "Pizza";
        Size size = Size.DEFAULT;
        String crust = "";
        ArrayList<Topping> toppings = new ArrayList<>();
        String sauce = "";
        while (sauce.isEmpty()) {
            switch (Util.screen) {
                case 1 -> size = pizzaSizePrompt(size);
                case 2 -> crust = crustPrompt(crust);
                case 3 -> sauce = pizzaSaucePrompt(sauce);
                case 0 -> {
                    return;
                }
            }
        }
        do {
            optionSelection = Util.userPrompt(Messages.PIZZA_SCREEN_OPTIONS);
            switch (optionSelection) {
                case "1" -> size = pizzaSizePrompt(size);
                case "2" -> crust = crustPrompt(crust);
                case "3" -> sauce = pizzaSaucePrompt(sauce);
                case "4" -> toppings = userPromptTopping(toppings, new Meat());
                case "5" -> toppings = userPromptTopping(toppings, new Cheese());
                case "6" -> toppings = userPromptTopping(toppings, new Regular());
                case "7" -> toppings = userPromptTopping(toppings, new Side());
                case "8" -> pizza = true;
                case "0" -> {
                    return;
                }
            }
        } while (!pizza);
        Pizza newPizza = new Pizza(name, size, crust, toppings, sauce);
        confirmItem(newPizza);
    }

    public String pizzaSaucePrompt (String sauce) {
        String optionSelection = Util.userPrompt(Messages.SAUCE_SCREEN_OPTIONS);
        switch (optionSelection) {
            case "1" -> sauce = "Marinara";
            case "2" -> sauce = "Alfredo";
            case "3" -> sauce = "Pesto";
            case "4" -> sauce = "BBQ";
            case "5" -> sauce = "Buffalo";
            case "6" -> sauce = "Olive Oil";
            case "0" -> {
                Util.screen --;
                return sauce;
            }
            default -> {
                break;
            }
        }
        if (!sauce.isEmpty()) {
            Util.screen ++;
        }
        return sauce;
    }

    public Size pizzaSizePrompt (Size size) {
        String optionSelection = Util.userPrompt(Messages.PIZZA_SIZE_SCREEN_OPTIONS);
        switch (optionSelection) {
            case "1" -> size = Size.SMALL;
            case "2" -> size = Size.MEDIUM;
            case "3" -> size = Size.LARGE;
            case "0" -> {
                Util.screen --;
                return size;
            }
            default -> {
                break;
            }
        }
        if (!size.equals(Size.DEFAULT)) {
            Util.screen ++;
        }
        return size;
    }

    public String crustPrompt (String crust) {
        String optionSelection = Util.userPrompt(Messages.PIZZA_CRUST_SCREEN_OPTIONS);
        switch (optionSelection) {
            case "1" -> crust = "Thin";
            case "2" -> crust = "Regular";
            case "3" -> crust = "Thick";
            case "4" -> crust = "Cauliflower";
            case "0" -> {
                Util.screen --;
                return crust;
            }
            default -> {
                break;
            }
        }
        if (!crust.isEmpty()) {
            Util.screen ++;
        }
        return crust;
    }

    public ArrayList<Topping> userPromptTopping (ArrayList<Topping> toppings,Topping topping) {
        String optionSelection = "";
        optionSelection = Util.userPrompt(Messages.USER_PROMPT_TOPPING_OPTIONS(topping));
        switch (optionSelection) {
            case "y" -> {
                toppings = addTopping(toppings, topping);
            }
            case "n" -> Util.screen ++;
            case "0" -> {
                Util.screen --;
                return toppings;
            }
            default -> {
                return toppings;
            }
        }
        return toppings;
    }

    public ArrayList<Topping> addTopping (ArrayList<Topping> toppings, Topping topping) {
        int numOptionSelection = -1;
        int extra = -1;
        numOptionSelection = Util.userPromptInt(Messages.TOPPING_SCREEN_OPTIONS(topping.getOptions()));
        if (numOptionSelection == 0) {
            return toppings;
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
            return toppings;
        }
        toppings.add(topping);
        return toppings;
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
