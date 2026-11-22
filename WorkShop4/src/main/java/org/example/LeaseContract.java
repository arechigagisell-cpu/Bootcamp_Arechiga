package org.example;

public class LeaseContract extends Contract{
    public LeaseContract(String data, String customerName, String customerEmail, Vehicle vehicleSold) {
        super(data, customerName, customerEmail, vehicleSold);
    }
    public  double getExpectedEndingValue(){
        return getVehicleSold().getPrice().doubleValue() * 0.50;
    }
    public double getLeaseFee(){
        return getVehicleSold().getPrice().doubleValue() * 0.07;
    }
    @Override
    public double getTotalPrice(){
        return getExpectedEndingValue() + getLeaseFee();
    }
    @Override
    public double getMonthlyPayment(){
        return calculateLoanPayment(getTotalPrice(),0.04,36);
    }
}
