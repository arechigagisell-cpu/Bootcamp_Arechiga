package org.example.menu;

public class GardenClub extends Sandwich {
    public GardenClub(Size size){
        super("The Garden Club","Sourdough",size);
        addTopping(new Topping("Mozzarella Cheese","PREMIUM",0));
        addTopping(new Topping("Avocado", "REGULAR",0));
        addTopping(new Topping("Cucumbers", "REGULAR",0));
        addTopping(new Topping("Arugula","REGULAR", 0));
        addTopping(new Topping("Garlic Aioli","CONDIMENT",0));
    }
}
