package org.example;

import java.math.BigDecimal;

public class House extends Asset{
    private String address;
    private int condition;
    private int squareFoot;
    private int lotSize;

    public House(String description, BigDecimal originalCost, String dateAcquired, String address, int lotSize, int squareFoot, int condition) {
        super(description, originalCost, dateAcquired);
        this.address = address;
        this.lotSize = lotSize;
        this.squareFoot = squareFoot;
        this.condition = condition;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getLotSize() {
        return lotSize;
    }

    public void setLotSize(int lotSize) {
        this.lotSize = lotSize;
    }

    public int getSquareFoot() {
        return squareFoot;
    }

    public void setSquareFoot(int squareFoot) {
        this.squareFoot = squareFoot;
    }

    public int getCondition() {
        return condition;
    }

    public void setCondition(int condition) {
        this.condition = condition;
    }
    @Override
    public BigDecimal getValue(){
        BigDecimal pricePerSquareFoot;

        if (condition ==1){
            pricePerSquareFoot = new BigDecimal("180.00");
        }else if (condition == 2){
            pricePerSquareFoot = new BigDecimal("130.00");
        }else if (condition == 3){
            pricePerSquareFoot = new BigDecimal("90.00");
        }else {
            pricePerSquareFoot = new BigDecimal("80.00");
        }
        BigDecimal houseValue = pricePerSquareFoot.multiply(BigDecimal.valueOf(lotSize));
        BigDecimal lotValue = new BigDecimal("0.25").multiply(BigDecimal.valueOf(lotSize));

        return houseValue.add(lotValue);
    }
}
