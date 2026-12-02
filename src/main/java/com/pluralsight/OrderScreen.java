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
                case "4" -> optionSelect = checkOut();
                case "5" -> removeItem();
                case "0" -> {
                    break;
                }
                default -> {
                    System.err.println("Invalid Entry Please Try Again");
                    break;
                }
            }
        } while (!optionSelect.equals("0"));
    }

    private void removeItem() {
       ArrayList<Integer> indexes = cart.getItems();
        int optionSelection = -1;
        if (indexes.isEmpty()) {
            Util.userPrompt(Messages.EMPTY_CART);
            return;
        }
        optionSelection = Util.userPromptInt(Messages.REMOVE_ITEM);
        try {
            if (optionSelection == 0 || optionSelection == -1) {
                return;
            }
            cart.removeItem(indexes.get(optionSelection - 1));
        } catch (IndexOutOfBoundsException e) {
            System.err.println("Invalid Entry Try Again");
        }
    }

    private String checkOut() {
        int optionSelection = -1;
        if (cart.isEmpty()) {
            Util.userPrompt(Messages.EMPTY_CART);
        } else {
            System.out.println(cart.getBill());
            optionSelection = Util.userPromptExtra(Messages.CONFIRM_PURCHASE);
            if (optionSelection == 1) {
                ReceiptWriter.writeReceipt(cart);
                return "0";
            }
        }
        return "1";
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
                        System.err.println("Invalid Entry Please Try Again");
                        break;
                    }
                }
            } while (name.isEmpty());
            do {
                optionSelection = Util.userPrompt(Messages.DRINK_SIZES_SCREEN_OPTIONS);
                switch (optionSelection) {
                    case "1" -> size = Size.SMALL;
                    case "2" -> size = Size.MEDIUM;
                    case "3" -> size = Size.LARGE;
                    case "0" -> name = "";
                    default -> {
                        System.err.println("Invalid Entry Please Try Again");
                        break;
                     }
                }
            } while (!optionSelection.equals("0") && size == Size.DEFAULT);
        } while (name.isEmpty());
        Drink drink = new Drink(name, size);
        confirmItem(drink);
    }

    private void addGarlicKnots () {
        GarlicKnot garlicKnot = new GarlicKnot();
        confirmItem(garlicKnot);
    }

    private void addPizza () {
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
                case "4" -> toppings = addTopping(toppings, new Meat());
                case "5" -> toppings = addTopping(toppings, new Cheese());
                case "6" -> toppings = addTopping(toppings, new Regular());
                case "7" -> toppings = addTopping(toppings, new Side());
                case "8" -> {
                    Pizza newPizza = new Pizza(name, size, crust, toppings, sauce);
                    pizza = confirmItem(newPizza);
                }
                case "0" -> {
                    break;
                }
                default -> {
                    System.err.println("Invalid Entry Please Try Again");
                    break;
                }
            }
        } while (!pizza && !optionSelection.equals("0"));
        Topping.resetToppingLists();

    }

    private String pizzaSaucePrompt (String sauce) {
        String optionSelection = Util.userPrompt(Messages.SAUCE_SCREEN_OPTIONS);
        switch (optionSelection) {
            case "1" -> sauce = "Marinara";
            case "2" -> sauce = "Alfredo";
            case "3" -> sauce = "Pesto";
            case "4" -> sauce = "BBQ";
            case "5" -> sauce = "Buffalo";
            case "6" -> sauce = "Olive Oil";
            case "7" -> sauce = "No Sauce";
            case "0" -> {
                Util.screen --;
                return sauce;
            }
            default -> {
                System.err.println("Invalid Entry Please Try Again");
                break;
            }
        }
        if (!sauce.isEmpty()) {
            Util.screen ++;
        }
        return sauce;
    }

    private Size pizzaSizePrompt (Size size) {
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
                System.err.println("Invalid Entry Please Try Again");
                break;
            }
        }
        if (!size.equals(Size.DEFAULT)) {
            Util.screen ++;
        }
        return size;
    }

    private String crustPrompt (String crust) {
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
                System.err.println("Invalid Entry Please Try Again");
                break;
            }
        }
        if (!crust.isEmpty()) {
            Util.screen ++;
        }
        return crust;
    }

    private ArrayList<Topping> addTopping (ArrayList<Topping> toppings, Topping topping) {
        int numOptionSelection = -1;
        numOptionSelection = Util.userPromptInt(Messages.TOPPING_SCREEN_OPTIONS(topping.getOptions()));
        if (numOptionSelection == 0 || numOptionSelection == -1) {
            return toppings;
        }
        try {
            topping.setName(topping.getOptions().get(numOptionSelection - 1));
            if (topping.replaceTopping(topping.getName())) {
                topping.setName(topping.getOptions().get(numOptionSelection - 1));
                return removeTopping(toppings, topping.getName());
            }
            if (!(topping instanceof Regular) && !(topping instanceof Side)) {
                topping.setExtra(Util.userPromptExtra(Messages.EXTRA_SCREEN_OPTIONS));
            }
        } catch (Exception e) {
            System.err.println("Invalid Entry");
            return toppings;
        }
        toppings.add(topping);
        return toppings;
    }

    private ArrayList<Topping> removeTopping(ArrayList<Topping> toppings, String name) {
        for (Topping currentTopping : toppings) {
            if (currentTopping.getName().equals(name)) {
                toppings.remove(currentTopping);
                return toppings;
            }
        }
        return toppings;
    }

    public boolean confirmItem (Item item) {
        String optionSelection = "";
        do {
            optionSelection = Util.userPrompt(Messages.CONFIRM_ITEM(item));
            switch (optionSelection) {
                case "y" -> {
                    cart.addItem(item);
                    return true;
                }
                case "n" -> {
                    break;
                }
                default -> {
                    System.err.println("Invalid Entry Please Try Again");
                    break;
                }
            }
        } while (!optionSelection.equalsIgnoreCase("y") && !optionSelection.equalsIgnoreCase("n"));
        return false;
    }
}
