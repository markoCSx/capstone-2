package com.pluralsight;

public class Topping{
    private String name;
    private String type;
    private boolean extra;

    public Topping(String name, String type, boolean extra) {
        this.name = name;
        this.type = type;
        this.extra = extra;
    }

    public boolean getExtra () {
        return extra;
    }

    @Override
    public String toString() {
        return this.type;
    }
}
