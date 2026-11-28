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
        } while (!Util.userPrompt().equalsIgnoreCase("0"));
    }

    private void printOptions () {
        System.out.println(orderScreenOptions);
    }
}
