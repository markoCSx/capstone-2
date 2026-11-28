package com.pluralsight;

public class HomeScreen {
    private String welcomeMessage = """
            Welcome!
            """;

    private String homeScreenOptions = """
                    Please choose one of the options presented below
                    1) New Order
                    0) Exit
                    """;

    public void homeScreenDisplay () {
        printWelcomeMessage();
        do {
            printOptions();
        } while (!selectOption(Util.userPrompt()).equalsIgnoreCase("0"));
    }

    private String selectOption (String option) {
        switch (option) {
            case "1" -> processNewOrder();
            default -> {
                return option;
            }
        }
        return option;
    }

    private void processNewOrder () {
        OrderScreen newOrder = new OrderScreen();
        newOrder.orderScreenDisplay();
    }

    private void printWelcomeMessage () {
        System.out.println(welcomeMessage);
    }

    private void printOptions () {
        System.out.println(homeScreenOptions);
    }
}
