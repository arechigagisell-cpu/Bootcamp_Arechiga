package org.example.menu;

public class Side extends MenuItem {
    public Side(String name){
        super(name);
    }
    @Override
    public double getPrice(){
        return 1.50;
    }
    @Override
    public String getDetails(){
        return String.format("%s | $%.2f", getName(),getPrice());
    }
}
