package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Order {
    private ArrayList<Item> cart;

    //When constructed create an ArrayList of Items
    public Order () {
        cart = new ArrayList<>();
    }

    //Adds argument to ArrayList
    public void addItem (Item item) {
        cart.add(item);
    }

    //Checks if Field ArrayList (cart) is empty returns true/false
    public boolean isEmpty() {
        if (cart.isEmpty()) {
            return true;
        }
        return false;
    }

    //takes the index that was prompted from the user and removes the Item
    public void removeItem(int index) {
        cart.remove(index);
    }

    //creates an ArrayList of integers based on how the items were displayed for the user to select as an Item to remove
    public ArrayList<Integer> getItems(){
        //variable used to print a first time String, only if there is an instance of an Item and only once
        boolean pizza = false;
        boolean drink = false;
        boolean side = false;
        //to display the user what they should input to remove the specific Item
        int counter = 1;
        //index in order of displayed Items
        ArrayList<Integer> indexes = new ArrayList<>();
        //initiating Strings to be collected and printed to screen
        String pizzaReceipt = "";
        String drinkReceipt = "";
        String sideReceipt = "";
        for (Item item : cart) {
            if (item instanceof Pizza) {
                if (!pizza){
                    //prints only once if theres a pizza
                    pizzaReceipt += "Pizza(s)---------------------------------\n";
                    pizza = true;
                }
                //adds the "index" to the description of the Item
                pizzaReceipt += counter + ". " + item + "\n";
                counter ++;
                indexes.add(cart.indexOf(item));
            }
            if (item instanceof Drink) {
                if (!drink){
                    //prints only once if there's a drink
                    drinkReceipt += "Drink(s)---------------------------------\n";
                    drink = true;
                }
                //adds the "index" to the description of the Item
                drinkReceipt += counter + ". " + item + "\n";
                counter ++;
                indexes.add(cart.indexOf(item));
            }
            if (item instanceof GarlicKnot) {
                if (!side){
                    //prints only once if there's a side
                    sideReceipt += "Side(s)----------------------------------\n";
                    side = true;
                }
                //adds the "index" to the description of the Item
                sideReceipt += counter + ". " + item + "\n";
                counter ++;
                indexes.add(cart.indexOf(item));
            }
        }
        //puts the strings together for a print
        String receipt = pizzaReceipt + drinkReceipt + sideReceipt + "-----------------------------------------\n";
        System.out.println(receipt);
        //Sends the sorted index to match the displayed Items
        return indexes;
    }

    //prints all the items with total cost at the end
    public String getBill () {
        BigDecimal bill = BigDecimal.ZERO;
        boolean pizza = false;
        boolean drink = false;
        boolean side = false;
        String pizzaReceipt = "";
        String drinkReceipt = "";
        String sideReceipt = "";
        for (Item item : cart) {
            if (item instanceof Pizza) {
                if (!pizza){
                    pizzaReceipt += "Pizza(s)---------------------------------\n";
                    pizza = true;
                }
                pizzaReceipt += item + "\n";
            }
            if (item instanceof Drink) {
                if (!drink){
                    drinkReceipt += "Drink(s)---------------------------------\n";
                    drink = true;
                }
                drinkReceipt += item + "\n";
            }
            if (item instanceof GarlicKnot) {
                if (!side){
                    sideReceipt += "Side(s)----------------------------------\n";
                    side = true;
                }
                sideReceipt += item + "\n";
            }
            bill = bill.add(item.getCost());
        }
        return pizzaReceipt + drinkReceipt + sideReceipt + "-----------------------------------------\n" + String.format("Total %34s", "$" + bill);
    }

}
