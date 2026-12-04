package org.example.menu;

public class TokyoClub extends Sandwich {
    public TokyoClub(Size size){
        super("The Tokyo Club", "Japanese Milk Bread",size);
        addTopping(new Topping(Meat.TURKEY,0));
        addTopping(new Topping(Meat.BACON,0));
        addTopping(new Topping("Swiss Cheese", "PREMIUM", 0));
        addTopping(new Topping("Lettuce", "REGULAR", 0));
        addTopping(new Topping("Tomatoes","REGULAR",0));
        addTopping(new Topping("Japanese Mayo","CONDIMENT",0));
    }
}
