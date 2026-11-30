package com.pluralsight;

public class HomeScreen {

    public void homeScreenDisplay () {
        System.out.println(Messages.WELCOME_MESSAGE);
        do {
            System.out.println(Messages.HOME_SCREEN_OPTIONS);
            Util.optionSelect = Util.userPrompt();
            if (Util.optionSelect.equals("1")) { processNewOrder(); }
        } while (!Util.optionSelect.equals("0"));
    }

    private void processNewOrder () {
        OrderScreen newOrder = new OrderScreen();
        newOrder.orderScreenDisplay();
    }

}
