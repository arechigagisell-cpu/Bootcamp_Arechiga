package org.example;

import java.math.BigDecimal;
import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ArrayList<Asset> sweetAssets = new ArrayList<>();

        House cozyCottage = new House("Cozy Cottage",new BigDecimal("250000.00"),"03/14/202","123 Daisy Lane",5000,1800,1);
        House vacationVilla = new House("Dream Vacation Villa",new BigDecimal("320000.00"),"06/10/2022","88 Palm Tree Road",6500,2200,2);
        Vehicle pinkSedan = new Vehicle("Pink Sparkle Sedan",new BigDecimal("28000.00"),"08/01/2021","Honda Civic",85000,2021);
        Vehicle adventureTruck = new Vehicle("Adventure Truck",new BigDecimal("40000"),"11/20/2025","Ford F-150",145000,2025);

        sweetAssets.add(cozyCottage);
        sweetAssets.add(vacationVilla);
        sweetAssets.add(pinkSedan);
        sweetAssets.add(adventureTruck);

        System.out.println("\uD83C\uDF38 Welcome to the Sweet Asset Manager \uD83C\uDF38");
        System.out.println("✨ Let's explore your assets! ✨");
        System.out.println("================================================");

        for (Asset asset : sweetAssets){
            System.out.println();
            System.out.println("\uD83D\uDC95" + asset.getDescription());
            System.out.println("-------------------------------------------------");

            System.out.println("Date Acquired: " + asset.getDateAcquired());
            System.out.println("original Cost: $" + asset.getOriginalCost());
            System.out.printf("Current Value: $%,.2f%n", asset.getValue());

            if (asset instanceof House){
                House house = (House) asset;
                System.out.println("\uD83C\uDFE1 Address: " + house.getAddress());
            }else if (asset instanceof Vehicle){
                Vehicle vehicle = (Vehicle) asset;
                System.out.println("\uD83D\uDE97 Vehicle: " + vehicle.getYear() + " " + vehicle.getMakeModel());
            }
            System.out.println("--------------------------------------------------");
        }
        System.out.println();
        System.out.println("\uD83C\uDF37 All assets have been displayed!");
        System.out.println("✨ Thanks for visiting Sweet Asset manager! ✨");
    }
}