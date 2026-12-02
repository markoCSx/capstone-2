package com.pluralsight;

import java.util.List;

public class Messages {

    public static String WELCOME_MESSAGE = """
            Welcome!
            """;

    public static String HOME_SCREEN_OPTIONS = """
                    Please select one of the options presented below
                    1) New Order
                    0) Exit
                    """;

    public static String ORDER_SCREEN_OPTIONS = """
                Select an Option
                1) Add Pizza
                2) Add Drink
                3) Add Garlic Knots
                4) Checkout
                5) Remove an Item
                0) Cancel Order
                """;

    public static String DRINK_SCREEN_OPTIONS = """
            Pick a Flavor
            1) Pepsi
            2) Coca-Cola
            3) Dr Pepper
            4) Health Potion
            5) Mana Potion
            0) Cancel Drink
            """;

    public static String DRINK_SIZES_SCREEN_OPTIONS = """
            Select a size
            1) Small
            2) Medium
            3) Large
            0) Change Drink
            """;

    public static String CONFIRM_ITEM (Item item) {
        return "Add to cart\n" + item + "\n(Y/N)";
    }

    public static String EMPTY_CART = """
            Cart is empty
            (Enter to continue)
            """;

    public static String REMOVE_ITEM = """
            0. Cancel
            Remove Item: (number)
            """;

    public static String CONFIRM_PURCHASE = """
            Confirm Purchase (Y/N)
            """;

    public static String PIZZA_SIZE_SCREEN_OPTIONS = """
            Select a size
            1) Small
            2) Medium
            3) Large
            0) Go back
            """;

    public static String PIZZA_CRUST_SCREEN_OPTIONS = """
            Select a Crust
            1) Thin
            2) Regular
            3) Thick
            4) Cauliflower
            0) Go back
            """;

    public static String EXTRA_SCREEN_OPTIONS = """
            Would you like extra?
            (Y/N)
            """;

    public static String PIZZA_SCREEN_OPTIONS = """
            Select an option
            1) Change size
            2) Change crust
            3) Change sauce
            4) Add/Remove meat toppings
            5) Add/Remove cheese toppings
            6) Add/Remove regular toppings
            7) Add/Remove sides
            8) Confirm Pizza
            0) Cancel Pizza
            """;

    public static String SAUCE_SCREEN_OPTIONS = """
            Select a Sauce
            1) Marinara
            2) Alfredo
            3) Pesto
            4) BBQ
            5) Buffalo
            6) Olive Oil
            7) No Sauce
            0) Go back
            """;

    public static String USER_PROMPT_TOPPING_OPTIONS(Topping topping) {
        return "(0) to go back\n" + "Would you like to add " + topping + " toppings?\n(Y/N)";
    }

    public static String TOPPING_SCREEN_OPTIONS(List<String> type) {
        String toppingsString = "Pick a Topping\n";
        for (int i = 0; i < type.size(); i++) {
            toppingsString += i + 1 + ") " + type.get(i) + " \n";
        }
        toppingsString += "0) Back";
        return toppingsString;
    }
}
