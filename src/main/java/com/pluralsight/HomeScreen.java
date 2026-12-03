package com.pluralsight;

public class HomeScreen {

    //Method to get the main app running to place an order
    public void homeScreenDisplay () {
        String optionSelection = "";
        //Outside the do/while loop so it only welcomes once
        System.out.println(Messages.WELCOME_MESSAGE);
        do {
            //Prompts user input whether they'd like to make an order or exit
            optionSelection = Util.userPrompt(Messages.HOME_SCREEN_OPTIONS);
            switch (optionSelection) {
                case "1" -> processNewOrder();
                //0 is here and not set to return for a smooth exit out of the method and so the error message doesn't get printed
                case "0" -> {
                    break;
                }
                default -> {
                    //When an option isn't supported
                    System.err.println("Invalid Option Please Try Again");
                }
            }
            //When user wants to exit menu
        } while (!optionSelection.equals("0"));
    }

    //Method to start the order
    private void processNewOrder () {
        OrderScreen newOrder = new OrderScreen();
        newOrder.orderScreenDisplay();
    }

}
