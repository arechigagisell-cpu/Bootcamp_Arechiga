package org.example.menu;

public class Drink extends MenuItem {
    private Size size;

    public Drink(String name, Size size){
        super(name);
        this.size = size;
    }

    @Override
    public double getPrice() {
        if (size == Size.SMALL){
            return 2.00;
        }
        if (size == Size.MEDIUM){
            return 2.50;
        }
        return 3.00;
    }
    @Override
    public String getDetails(){
        return String.format("%s | %s | $%.2f",getName(),size,getPrice());
    }
    @Override
    public String getOrderName(){
        String sizeName = size.name().toLowerCase(java.util.Locale.ROOT);
        return Character.toUpperCase(sizeName.charAt(0))
                + sizeName.substring(1) + " " + getName();
    }
}
