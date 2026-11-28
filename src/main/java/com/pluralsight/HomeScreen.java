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
        } while (!Util.userPrompt().equalsIgnoreCase("0"));
    }

    private void printWelcomeMessage () {
        System.out.println(welcomeMessage);
    }

    private void printOptions () {
        System.out.println(homeScreenOptions);
    }
}
