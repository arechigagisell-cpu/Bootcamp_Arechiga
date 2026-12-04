package org.example.menu;

import java.util.ArrayList;
import java.util.Locale;

public class Sandwich extends MenuItem {
    private String bread;
    private Size size;
    private boolean toasted;
    private String includedSide = "None";
    private ArrayList<Topping> toppings = new ArrayList<>();

    public Sandwich(String name, String bread,Size size) {
        super(name);
        this.bread = bread;
        this.size = size;
    }

    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    public void setToasted(boolean toasted) {
        this.toasted = toasted;
    }

    public void setIncludedSide(String side) {
        includedSide = side;
    }

    public boolean hasTopping(String name) {
        for (Topping topping : toppings) {
            if (topping.getName().equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }

    public void addExtras(String name, int amount) {
        for (Topping topping : toppings) {
            if (topping.getName().equalsIgnoreCase(name)) {
                topping.addExtras(amount);
                return;
            }
        }
    }

    public void removeTopping(String name) {
        for (int i = 0; i < toppings.size(); i++) {
            if (toppings.get(i).getName().equalsIgnoreCase(name)) {
                toppings.remove(i);
                return;
            }
        }
    }

    @Override
    public double getPrice() {
        double price = switch(size){
            case SMALL -> 3.50;
            case MEDIUM -> 7.50;
            case LARGE -> 9.50;
        };
        for (Topping topping : toppings) {
            price += topping.getPrice(size);
        }
        return price;
    }

    @Override
    public String getDetails() {
        String details = getName() + " | " + bread;
        details += toasted ? " | Toasted" : " | Not toasted";
        details += "\n Included side: " + includedSide;

        for (Topping topping : toppings) {
            details += "\n - " + topping.getDetails();
        }

        return details + String.format("\n Price $%.2f", getPrice());
    }
    @Override
    public String getOrderName(){
        String sizeName = size.name().toLowerCase(Locale.ROOT);
        return Character.toUpperCase(sizeName.charAt(0)) + sizeName.substring(1) + " " + getName();
    }
    @Override
    public String getOrderDescription(){
        String description = bread + (toasted ? " · Toasted" : " · Untoasted");

        for (Topping topping : toppings){
            description += "\n" + topping.getDetails();
        }
        if (!"None".equalsIgnoreCase(includedSide)){
            description += "\nSide: " + includedSide;
        }
        return description;
    }
}