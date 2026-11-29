package com.pluralsight;

import java.util.ArrayList;

public class Order {
    private ArrayList<Item> cart;

    public Order () {
        cart = new ArrayList<>();
    }

    public void addItem (Item item) {
        cart.add(item);
    }

}
