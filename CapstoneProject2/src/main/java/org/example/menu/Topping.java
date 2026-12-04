package org.example.menu;

public class Topping {
    private String name;
    private String type;
    private int extras;

    public Topping(String name, String type, int extras){
        this.name = name;
        this.type = type;
        this.extras = extras;
    }
    public Topping(Meat meat, int extras){
        this(meat.getName(), "MEAT", extras);
    }
    public String getName(){
        return name;
    }
    // displays the topping name and any additional portions
    public String getDetails(){
        return name + (extras > 0 ? "(extra x" + extras + ")" : "");
    }
    public void addExtras(int amount){
        extras += amount;
    }
    //Calculates the price based on the topping type and extras
    public double getPrice(Size size){
        int multiplier = switch(size){
            case SMALL -> 1;
            case MEDIUM -> 2;
            case LARGE -> 3;
        };
        if (type.equals("MEAT")){
            return (1.00 + extras * 0.50) * multiplier;
        }
        if (type.equals("PREMIUM")){
            return (0.75 + extras * 0.30) * multiplier;
        }
        return 0;
    }
}
