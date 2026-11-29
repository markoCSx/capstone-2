package com.pluralsight;

public class Drink extends Item{
    private Menu size;
    public Drink(String name, Menu size) {
        super(name);
        this.size = size;
    }
}
