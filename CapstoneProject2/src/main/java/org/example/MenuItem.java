package org.example;

import java.awt.*;

public abstract class MenuItem {
    private String name;

    public MenuItem(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }
    public abstract double getPrice();
    public abstract String getDetails();
}
