package org.example;

import java.math.BigDecimal;
import java.time.Year;

public class Vehicle extends Asset{
    private String makeModel;
    private int year;
    private int odometer;

    public Vehicle(String description, BigDecimal originalCost, String dateAcquired, String makeModel, int odometer, int year) {
        super(description, originalCost, dateAcquired);
        this.makeModel = makeModel;
        this.odometer = odometer;
        this.year = year;
    }

    public String getMakeModel() {
        return makeModel;
    }

    public void setMakeModel(String makeModel) {
        this.makeModel = makeModel;
    }

    public int getOdometer() {
        return odometer;
    }

    public void setOdometer(int odometer) {
        this.odometer = odometer;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }
    @Override
    public BigDecimal getValue(){
        int currentYear = Year.now().getValue();
        int age = currentYear - year;
        BigDecimal value = getOriginalCost();

        if (age >= 0 && age <= 3){
            value = getOriginalCost().subtract(getOriginalCost().multiply(new BigDecimal("0.03")).multiply(BigDecimal.valueOf(age)));
        }else if (age >= 4 && age <= 6){
            value = getOriginalCost().subtract(getOriginalCost().multiply(new BigDecimal("0.06")).multiply(BigDecimal.valueOf(age)));
        }else if (age >= 7 && age <= 10){
            value = getOriginalCost().subtract(getOriginalCost().multiply(new BigDecimal("0.08")).multiply(BigDecimal.valueOf(age)));
        } else if (age > 10){
            value = new BigDecimal("1000.00");
        }
        String vehicleName = makeModel.toLowerCase();

        if (odometer > 100000 && !vehicleName.contains("honda") && !vehicleName.contains("toyota")){
            value = value.multiply(new BigDecimal("0.75"));
        }
        if (value.compareTo(BigDecimal.ZERO) < 0){
            value = BigDecimal.ZERO;
        }
        return value;
    }
}
