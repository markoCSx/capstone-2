package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Order {
    private ArrayList<Item> cart;

    public Order () {
        cart = new ArrayList<>();
    }

    public void addItem (Item item) {
        cart.add(item);
    }

    public boolean isEmpty() {
        if (cart.isEmpty()) {
            return true;
        }
        return false;
    }

    public void removeItem(int index) {
        cart.remove(index);
    }

    public ArrayList<Integer> getItems(){
        boolean option = false;
        int counter = 1;
        ArrayList<Integer> indexes = new ArrayList<>();
        String receipt = "";
        for (Item item : cart) {
            if (item instanceof Pizza) {
                if (!option){
                    receipt += "Pizza(s)---------------------------------\n";
                    option = true;
                }
                receipt += counter + ". " + item + "\n";
                counter ++;
                indexes.add(cart.indexOf(item));
            }
        }
        option = false;
        for (Item item : cart) {
            if (item instanceof Drink) {
                if (!option){
                    receipt += "Drink(s)---------------------------------\n";
                    option = true;
                }
                receipt += counter + ". " + item + "\n";
                counter ++;
                indexes.add(cart.indexOf(item));
            }
        }
        option = false;
        for (Item item : cart) {
            if (item instanceof GarlicKnot) {
                if (!option){
                    receipt += "Side(s)----------------------------------\n";
                    option = true;
                }
                receipt += counter + ". " + item + "\n";
                counter ++;
                indexes.add(cart.indexOf(item));
            }
        }
        receipt += "-----------------------------------------\n";
        System.out.println(receipt);
        return indexes;
    }

    public String getBill () {
        boolean option = false;
        BigDecimal bill = BigDecimal.ZERO;
        String receipt = "";
        for (Item item : cart) {
            if (item instanceof Pizza) {
                if (!option){
                    receipt += "Pizza(s)---------------------------------\n";
                    option = true;
                }
                receipt += item + "\n";
                bill = bill.add(item.getCost());
            }
        }
        option = false;
        for (Item item : cart) {
            if (item instanceof Drink) {
                if (!option){
                    receipt += "Drink(s)---------------------------------\n";
                    option = true;
                }
                receipt += item + "\n";
                bill = bill.add(item.getCost());
            }
        }
        option = false;
        for (Item item : cart) {
            if (item instanceof GarlicKnot) {
                if (!option){
                    receipt += "Side(s)----------------------------------\n";
                    option = true;
                }
                receipt += item + "\n";
                bill = bill.add(item.getCost());
            }
        }
        receipt += "-----------------------------------------\n";
        receipt += String.format("Total %34s", "$" + bill);
        return receipt;
    }

}
