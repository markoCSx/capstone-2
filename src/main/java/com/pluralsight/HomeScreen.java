package com.pluralsight;

public class HomeScreen {

    public void homeScreenDisplay () {
        String optionSelection = "";
        System.out.println(Messages.WELCOME_MESSAGE);
        do {
            optionSelection = Util.userPrompt(Messages.HOME_SCREEN_OPTIONS);
            switch (optionSelection) {
                case "1" -> processNewOrder();
                case "0" -> {
                    break;
                }
                default -> {
                    System.err.println("Invalid Option Please Try Again");
                }
            }
        } while (!optionSelection.equals("0"));
    }

    private void processNewOrder () {
        OrderScreen newOrder = new OrderScreen();
        newOrder.orderScreenDisplay();
    }

}
