package com.pluralsight;

import java.util.List;

public abstract class Topping{
    private String name;
    private String type;
    private boolean extra;
    public Topping(){

    }

    public Topping(String name, String type, int extra) {
        this.name = name;
        this.type = type;
        if (extra == 1) {
            this.extra = true;
        }
    }

    public abstract List<String> getOptions ();

    public String getName() {
        return this.name;
    }

    public String getType() {
        return this.type;
    }

    public boolean getExtra () {
        return extra;
    }

    @Override
    public String toString() {
        return this.type;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setExtra(int extra) {
        if (extra == 1) {
            this.extra = true;
        }
    }
}
