package org.pluralsight.cardealershipapi.models;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "vehicles")
public class Vehicle {

    @Id
    @Column(name = "VIN")
    private String vin;

    @Column(name = "model_year")
    private short modelYear;

    private String make;
    private String model;

    @Column(name = "vehicle_type")
    private String vehicleType;

    private String color;
    private int mileage;

    @Column(precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "SOLD")
    private boolean sold;

    public Vehicle() {
    }

    public Vehicle(String vin, short modelYear, String make,
                   String model, String vehicleType, String color,
                   int mileage, BigDecimal price, boolean sold) {

        this.vin = vin;
        this.modelYear = modelYear;
        this.make = make;
        this.model = model;
        this.vehicleType = vehicleType;
        this.color = color;
        this.mileage = mileage;
        this.price = price;
        this.sold = sold;
    }

    public String getVin() {
        return vin;
    }

    public void setVin(String vin) {
        this.vin = vin;
    }

    public short getModelYear() {
        return modelYear;
    }

    public void setModelYear(short modelYear) {
        this.modelYear = modelYear;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getMileage() {
        return mileage;
    }

    public void setMileage(int mileage) {
        this.mileage = mileage;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public boolean isSold() {
        return sold;
    }

    public void setSold(boolean sold) {
        this.sold = sold;
    }
}
