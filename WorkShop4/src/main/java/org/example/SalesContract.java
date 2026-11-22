package org.example;

public class SalesContract extends Contract{
    private static final double Sales_Tax_Rate = 0.05;
    private static final double Recording_Fee = 100.00;

    private boolean finance;


    public SalesContract(String data, String customerName, String customerEmail, Vehicle vehicleSold, boolean finance) {
        super(data, customerName, customerEmail, vehicleSold);
        this.finance = finance;
    }
    public boolean isFinance() {
        return finance;
    }
    public void setFinance(boolean finance) {
        this.finance = finance;
    }
    public double getSalesTaxAmount() {
        return getVehicleSold().getPrice().doubleValue() * Sales_Tax_Rate;
    }
    public double getRecordingFee() {
        return Recording_Fee;
    }
    public double getProcessingFee() {
        return getVehicleSold().getPrice().doubleValue() < 10000 ? 295.00 : 495.00;
    }
    @Override
    public double getTotalPrice(){
        return getVehicleSold().getPrice().doubleValue() + getSalesTaxAmount() + getRecordingFee() + getProcessingFee();
    }
    @Override
    public double getMonthlyPayment(){
        if (!finance){
            return 0;
        }
        if (getVehicleSold().getPrice().doubleValue() >= 10000){
            return calculateLoanPayment(getTotalPrice(), 0.0425, 48);
        }
        return calculateLoanPayment(getTotalPrice(), 0.0525,24);
    }
}
