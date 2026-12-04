package com.pluralsight;

import java.util.ArrayList;

public class OrderScreen {
    //The order that contains all the items and will be printed in the receipt
    private Order cart;

    //Constructor creates a new Order (cart)
    public OrderScreen () {
        this.cart = new Order();
    }

    //Main Menu the user navigates to add Items to their Order
    public void orderScreenDisplay () {
        String optionSelect = "";
        do {
            //Prompting user input
            optionSelect = Util.userPrompt(Messages.ORDER_SCREEN_OPTIONS);
            switch (optionSelect) {
                case "1" -> addPizza();
                case "2" -> addDrink();
                case "3" -> addGarlicKnots();
                case "4" -> optionSelect = checkOut();
                case "5" -> removeItem();
                //0 Empty intentionally for smooth exit and no error message
                case "0" -> {
                    break;
                }
                default -> {
                    //When an option isn't supported
                    System.err.println("Invalid Entry Please Try Again");
                    break;
                }
            }
            //When user wants to exit menu
        } while (!optionSelect.equals("0"));
    }

    //Method call when user wants to remove an Item from their Order (cart)
    private void removeItem() {
        //ArrayList of saved indexes so the Items get displayed in any Order
       ArrayList<Integer> indexes = cart.getItems();
        int optionSelection = -1;
        //If users Order is empty they are notified and returned to the previous menu
        if (indexes.isEmpty()) {
            Util.userPrompt(Messages.EMPTY_CART);
            return;
        }
        //No switch statement because any amount of items can be displayed
        optionSelection = Util.userPromptInt(Messages.REMOVE_ITEM);
        try {
            //Checking user input for a 0 or an unchanged optionSelection (Because of an unsupported input) to exit method menu
            //-1 to not have a duplicate error message from Util.userPromptInt
            if (optionSelection == 0 || optionSelection == -1) {
                return;
            }
            cart.removeItem(indexes.get(optionSelection - 1));
        } catch (IndexOutOfBoundsException e) {
            //Notification that their action couldn't be processed
            System.err.println("Invalid Entry Try Again");
        }
    }

    //When user chooses to complete their order
    private String checkOut() {
        int optionSelection = -1;
        //Can't check out if there are no Items in the Order (cart)
        if (cart.isEmpty()) {
            Util.userPrompt(Messages.EMPTY_CART);
        } else {
            //Shows user their Order (cart) List
            System.out.println(cart.getBill());
            //Gives user option to confirm or decline their Order
            optionSelection = Util.userPromptYesNoQuestion(Messages.CONFIRM_PURCHASE);
            if (optionSelection == 1) {
                ReceiptWriter.writeReceipt(cart);
                //Returns 0 to exit the main menu and go back to the home screen
                return "0";
            }
        }
        //Returns 1 to exit to the main menu and continue modifying their order
        return "1";
    }

    //Add a drink to the Order (cart)
    private void addDrink () {
        String optionSelection = "";
        //Flavor selected
        String name = "";
        //Default to know if size was modified
        Size size = Size.DEFAULT;
        do {
            do {
                //Prompt user with hard coded drink options
                optionSelection = Util.userPrompt(Messages.DRINK_SCREEN_OPTIONS);
                //Uses user input to name their drink for later construction
                switch (optionSelection) {
                    case "1" -> name = "Pepsi";
                    case "2" -> name = "Coca-Cola";
                    case "3" -> name = "Dr Pepper";
                    case "4" -> name = "Health Potion";
                    case "5" -> name = "Mana Potion";
                    //Hard coded exit to be able to swap between size selection and flavor selection
                    case "0" -> {
                        return;
                    }
                    default -> {
                        //For unsupported input
                        System.err.println("Invalid Entry Please Try Again");
                        break;
                    }
                }
                //Can't move onto size without a flavor selected
            } while (name.isEmpty());
            do {
                //Hard coded selection of sizes and message
                optionSelection = Util.userPrompt(Messages.DRINK_SIZES_SCREEN_OPTIONS);
                //Sets drink size
                switch (optionSelection) {
                    case "1" -> size = Size.SMALL;
                    case "2" -> size = Size.MEDIUM;
                    case "3" -> size = Size.LARGE;
                    //resets name to empty to run through flavor options again
                    case "0" -> name = "";
                    default -> {
                        //For unsupported input
                        System.err.println("Invalid Entry Please Try Again");
                        break;
                     }
                }
                //When option is 0 exit loop or when size is not the default
            } while (!optionSelection.equals("0") && size == Size.DEFAULT);
            //loop through flavor and sizes until user chooses to leave through flavor selection
        } while (name.isEmpty());
        //If name and size are selected make a drink
        Drink drink = new Drink(name, size);
        //Prompt user to confirm their Item choice to add to the Order (cart)
        confirmItem(drink);
    }

    //Add garlic knots to the Order (cart)
    private void addGarlicKnots () {
        //Creates an garlicKnot object
        GarlicKnot garlicKnot = new GarlicKnot();
        //Prompts user to add to Order (cart)
        confirmItem(garlicKnot);
    }

    //Creating a pizza object method
    private void addPizza () {
        //a static variable found in Util to be accessed easier throughout the methods
        Util.screen = 1;
        //variable to see if the pizza was made
        boolean pizza = false;
        String optionSelection = "";
        //Default, Item requires a name
        String name = "Pizza";
        //Defaults for initialization issues
        Size size = Size.DEFAULT;
        String crust = "";
        String sauce = "";
        //initialization of Toppings ArrayList to hold all the user selected toppings
        ArrayList<Topping> toppings = new ArrayList<>();
        //a while loop instead to skip the menu if it was already go through
        //first and only 3 options necessary to making a pizza
        while (sauce.isEmpty()) {
            switch (Util.screen) {
                case 1 -> size = pizzaSizePrompt(size);
                case 2 -> crust = crustPrompt(crust);
                case 3 -> sauce = pizzaSaucePrompt(sauce);
                case 0 -> {
                    //Hard coded exit of menu
                    return;
                }
            }
        }
        //whole pizza menu (including the previous options)
        do {
            optionSelection = Util.userPrompt(Messages.PIZZA_SCREEN_OPTIONS);
            //Menu navigation
            switch (optionSelection) {
                case "1" -> size = pizzaSizePrompt(size);
                case "2" -> crust = crustPrompt(crust);
                case "3" -> sauce = pizzaSaucePrompt(sauce);
                case "4" -> toppings = addTopping(toppings, new Meat());
                case "5" -> toppings = addTopping(toppings, new Cheese());
                case "6" -> toppings = addTopping(toppings, new Regular());
                case "7" -> toppings = addTopping(toppings, new Side());
                case "8" -> {
                    //8 is to create the pizza
                    Pizza newPizza = new Pizza(name, size, crust, toppings, sauce);
                    //confirmItem method returns a boolean because of this line
                    pizza = confirmItem(newPizza);
                }
                //For a smooth exit and error skip
                case "0" -> {
                    break;
                }
                default -> {
                    //For unsupported input
                    System.err.println("Invalid Entry Please Try Again");
                    break;
                }
            }
            //checks if pizza is true and if user input 0 to exit
        } while (!pizza && !optionSelection.equals("0"));
        //resets the static topping lists that were used to create the pizza
        Topping.resetToppingLists();
    }

    //method sauce menu selection
    //made separately to call multiple times, takes sauce returns sauce
    private String pizzaSaucePrompt (String sauce) {
        //prompts user input with displayed options
        String optionSelection = Util.userPrompt(Messages.SAUCE_SCREEN_OPTIONS);
        //Hard coded selection of sauces to choose from
        switch (optionSelection) {
            case "1" -> sauce = "Marinara";
            case "2" -> sauce = "Alfredo";
            case "3" -> sauce = "Pesto";
            case "4" -> sauce = "BBQ";
            case "5" -> sauce = "Buffalo";
            case "6" -> sauce = "Olive Oil";
            case "7" -> sauce = "No Sauce";
            case "0" -> {
                //screen menu change to go back one
                Util.screen --;
                //saves sauce input while navigating through the previous menu
                return sauce;
            }
            default -> {
                //For unsupported input
                System.err.println("Invalid Entry Please Try Again");
                break;
            }
        }
        //if a sauce was selected update the screen which this one would be the main pizza navigation menu
        if (!sauce.isEmpty()) {
            Util.screen ++;
        }
        //returns with the sauce
        return sauce;
    }

    //method to prompt user for the pizza object size
    private Size pizzaSizePrompt (Size size) {
        //prompts user with size options
        String optionSelection = Util.userPrompt(Messages.PIZZA_SIZE_SCREEN_OPTIONS);
        //user input translates to sizes
        switch (optionSelection) {
            case "1" -> size = Size.SMALL;
            case "2" -> size = Size.MEDIUM;
            case "3" -> size = Size.LARGE;
            case "0" -> {
                //returns and changes screen number to display previous screen menu
                Util.screen --;
                return size;
            }
            default -> {
                //For unsupported inputs
                System.err.println("Invalid Entry Please Try Again");
                break;
            }
        }
        //if the size was changed update screen number
        if (!size.equals(Size.DEFAULT)) {
            Util.screen ++;
        }
        //return with size
        return size;
    }

    //method for crust selection
    private String crustPrompt (String crust) {
        //prompts user for crust choice with displayed options
        String optionSelection = Util.userPrompt(Messages.PIZZA_CRUST_SCREEN_OPTIONS);
        switch (optionSelection) {
            case "1" -> crust = "Thin";
            case "2" -> crust = "Regular";
            case "3" -> crust = "Thick";
            case "4" -> crust = "Cauliflower";
            case "0" -> {
                //changes screen selection to previous menu
                Util.screen --;
                return crust;
            }
            default -> {
                //For unsupported inputs
                System.err.println("Invalid Entry Please Try Again");
                break;
            }
        }
        //if a selection was made update screen to reflect so
        if (!crust.isEmpty()) {
            //next screen
            Util.screen ++;
        }
        //return crust
        return crust;
    }

    //add topping selection, supports all types of toppings, handles removing topping as well
    private ArrayList<Topping> addTopping (ArrayList<Topping> toppings, Topping topping) {
        //using int for option selection
        int numOptionSelection = -1;
        //prompts user for selection and converts to int
        numOptionSelection = Util.userPromptInt(Messages.TOPPING_SCREEN_OPTIONS(topping.getOptions()));
        //if 0 or -1 (-1 if it wasn't changed caused by invalid input)
        if (numOptionSelection == 0 || numOptionSelection == -1) {
            //exit
            return toppings;
        }
        //In case input is a number not a present option
        try {
            //grabs the selected option from an ArrayList of toppings and sets the created toppings name from the selection
            //-1 because options are presented 1 off of the index
            topping.setName(topping.getOptions().get(numOptionSelection - 1));
            //Calls method replaceTopping, which replaces the topping in the ArrayList with "Remove" in front of it then returns false
            //If it already had remove in front of it changes it back then returns true then runs code below
            if (topping.replaceTopping(topping.getName())) {
                //uses the changed name (the version without "Remove")
                topping.setName(topping.getOptions().get(numOptionSelection - 1));
                //uses that name to now find the topping in the ArrayList and ELIMINATE IT
                return removeTopping(toppings, topping.getName());
            }
            //This is to skip asking user for extra of a topping
            if (!(topping instanceof Regular) && !(topping instanceof Side)) {
                //Prompts user if they want extra of the topping
                topping.setExtra(Util.userPromptYesNoQuestion(Messages.EXTRA_SCREEN_OPTIONS));
            }
        } catch (Exception e) {
            //if their input is not on the menu
            System.err.println("Invalid Entry");
            //turn back
            return toppings;
        }
        //after all the checks add the topping to the ArrayList then return it
        toppings.add(topping);
        return toppings;
    }

    //takes an ArrayList of Topping and a Name then loops through all the toppings until it finds it, removes it then sends back new List
    private ArrayList<Topping> removeTopping(ArrayList<Topping> toppings, String name) {
        for (Topping currentTopping : toppings) {
            if (currentTopping.getName().equals(name)) {
                toppings.remove(currentTopping);
                return toppings;
            }
        }
        return toppings;
    }

    //takes an Item displays the Items description then prompts the user if they like what they see
    private boolean confirmItem (Item item) {
        String optionSelection = "";
        do {
            optionSelection = Util.userPrompt(Messages.CONFIRM_ITEM(item));
            switch (optionSelection) {
                case "y" -> {
                    cart.addItem(item);
                    return true;
                }
                case "n" -> {
                    //for continuity and avoiding the error message
                    break;
                }
                default -> {
                    System.err.println("Invalid Entry Please Try Again");
                    break;
                }
            }
        } while (!optionSelection.equalsIgnoreCase("y") && !optionSelection.equalsIgnoreCase("n"));
        return false;
    }
}
