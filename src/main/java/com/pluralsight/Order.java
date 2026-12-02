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

    public String getBill () {
        BigDecimal bill = BigDecimal.ZERO;
        String receipt = "";
        for (Item item : cart) {
            if (item instanceof Pizza) {
                receipt += item + "\n";
                bill = bill.add(item.getCost());
            }
        }
        for (Item item : cart) {
            if (item instanceof Drink) {
                receipt += item + "\n";
                bill = bill.add(item.getCost());
            }
        }
        for (Item item : cart) {
            if (item instanceof GarlicKnot) {
                receipt += item + "\n";
                bill = bill.add(item.getCost());
            }
        }
        receipt += "Total $" + bill;
        return receipt;
    }

}
