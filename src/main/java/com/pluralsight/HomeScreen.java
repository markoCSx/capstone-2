package com.pluralsight;

public class HomeScreen {
    private String homeScreenOptions = """
                    1) New Order
                    0) Exit
                    """;

    public void homeScreenDisplay () {
        do {
            printOptions();
        } while (!Util.userPrompt().equalsIgnoreCase("0"));
    }

    public void printOptions () {
        System.out.println(homeScreenOptions);
    }
}
