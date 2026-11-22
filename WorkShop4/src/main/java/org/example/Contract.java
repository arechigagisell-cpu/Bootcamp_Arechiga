package org.example;

public abstract class Contract {
    private String data;
    private String customerName;
    private String customerEmail;
    private Vehicle vehicleSold;

    public Contract(String data, String customerName, String customerEmail, Vehicle vehicleSold) {
        this.data = data;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.vehicleSold = vehicleSold;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public Vehicle getVehicleSold() {
        return vehicleSold;
    }

    public void setVehicleSold(Vehicle vehicleSold) {
        this.vehicleSold = vehicleSold;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
    public abstract double getTotalPrice();
    public abstract double getMonthlyPayment();

    protected static double calculateLoanPayment(double principal, double annualRate, int months){
        double r = annualRate / 12.0;
        return principal * r / (1 - Math.pow(1 + r, - months));
    }
}
