package org.example.menu;

public enum Meat {
    TURKEY("Turkey"),
    HAM("Ham"),
    GRILLED_CHICKEN("Grilled Chicken"),
    BACON("Bacon"),
    SMOKED_SALMON("Smoked Salmon"),
    ROAST_BEEF("Roast Beef");

    private final String name;

    Meat(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }
}
