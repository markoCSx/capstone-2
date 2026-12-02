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

    public void getBill () {
        BigDecimal bill = BigDecimal.ZERO;
        for (Item item : cart) {
            if (item instanceof Pizza) {
                System.out.println(item);
                bill = bill.add(item.getCost());
            }
        }
        for (Item item : cart) {
            if (item instanceof Drink) {
                System.out.println(item);
                bill = bill.add(item.getCost());
            }
        }
        for (Item item : cart) {
            if (item instanceof GarlicKnot) {
                System.out.println(item);
                bill = bill.add(item.getCost());
            }
        }
        System.out.println("Total $" + bill);
    }

}
