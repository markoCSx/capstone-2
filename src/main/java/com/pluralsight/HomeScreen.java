package com.pluralsight;

public class HomeScreen {

    public void homeScreenDisplay () {
        String optionSelection = "";
        System.out.println(Messages.WELCOME_MESSAGE);
        do {
            optionSelection = Util.userPrompt(Messages.HOME_SCREEN_OPTIONS);
            if (optionSelection.equals("1")) { processNewOrder(); }
        } while (!optionSelection.equals("0"));
    }

    private void processNewOrder () {
        OrderScreen newOrder = new OrderScreen();
        newOrder.orderScreenDisplay();
    }

}
