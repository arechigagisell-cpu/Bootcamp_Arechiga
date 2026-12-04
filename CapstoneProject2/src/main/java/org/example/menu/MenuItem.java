package org.example.menu;

public abstract class MenuItem {
    private String name;

    public MenuItem(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }
    public String getOrderName(){
        return getName();
    }
    public String getOrderDescription(){
        return "";
    }
    public abstract double getPrice();
    public abstract String getDetails();
}
