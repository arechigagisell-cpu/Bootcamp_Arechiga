package org.example.menu;

public class GoldenCroissant extends Sandwich {
    public GoldenCroissant(Size size){
        super("The Golden Croissant","Butter Croissant",size);
        addTopping(new Topping(Meat.HAM,0));
        addTopping(new Topping("Cheddar Cheese","PREMIUM",0));
        addTopping(new Topping("Spinach","REGULAR",0));
        addTopping(new Topping("Honey Mustard", "CONDIMENT",0));
    }
}
