package com.pluralsight;

public class OrderScreen {
    private Order cart;
    private String orderScreenOptions = """
            1) Add Pizza
            2) Add Drink
            3) Add Garlic Knots
            4) Checkout
            0) Cancel Order
            """;

    public OrderScreen () {
        this.cart = new Order();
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

    }

    private void printOptions () {
        System.out.println(orderScreenOptions);
    }
}
