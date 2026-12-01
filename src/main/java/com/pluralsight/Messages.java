package com.pluralsight;

import java.util.List;

public class Messages {

    public static String WELCOME_MESSAGE = """
            Welcome!
            """;

    public static String HOME_SCREEN_OPTIONS = """
                    Please choose one of the options presented below
                    1) New Order
                    0) Exit
                    """;

    public static String ORDER_SCREEN_OPTIONS = """
                Pick an Option
                1) Add Pizza
                2) Add Drink
                3) Add Garlic Knots
                4) Checkout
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
            Pick a size
            1) Small
            2) Medium
            3) Large
            0) Change Drink
            """;

    public static String CONFIRM_ITEM (Item item) {
        return "Add to cart\n" + item + "\n(Y/N)";
    }

    public static String PIZZA_SIZE_SCREEN_OPTIONS = """
            Pick a size
            1) Small
            2) Medium
            3) Large
            0) Cancel Pizza
            """;

    public static String PIZZA_CRUST_SCREEN_OPTIONS = """
            Pick a Crust
            1) Thin
            2) Regular
            3) Thick
            4) Cauliflower
            0) Change Pizza Size
            """;

    public static String EXTRA_SCREEN_OPTIONS = """
            Would you like extra?
            (Y/N)
            """;

    public static String MEAT_SCREEN_OPTIONS = """
            (0) to go back
            Would you like to add a meat topping?
            (Y/N)
            """;

    public static String CHEESE_SCREEN_OPTIONS = """
            (0) to go back
            Would you like to add cheese?
            (Y/N)
            """;

    public static String USER_PROMPT_TOPPING_OPTIONS(Topping topping) {
        if (topping instanceof Meat) {
            return MEAT_SCREEN_OPTIONS;
        }
        if (topping instanceof Cheese) {
            return CHEESE_SCREEN_OPTIONS;
        }
        return "Blah";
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
