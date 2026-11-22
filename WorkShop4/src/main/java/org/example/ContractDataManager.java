package org.example;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class ContractDataManager {
    private static final  String FILE_NAME = "contracts.csv";

    public void saveContract(Contract contract){
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME,true))){
            writer.write(formatContract(contract));
            writer.newLine();
        }catch (IOException ex){
            System.out.println("Error saving contract: " + ex.getMessage());
        }
    }
    private String formatContract(Contract contract){
        Vehicle vehicle = contract.getVehicleSold();

        String common = String.join("|",contract.getData(),contract.getCustomerName(),contract.getCustomerEmail(),String.valueOf(vehicle.getVin()),String.valueOf(vehicle.getYear()),vehicle.getMake(),vehicle.getModel(),vehicle.getVehicleType(),vehicle.getColor(),String.valueOf(vehicle.getOdometer()),String.format("%.2f",vehicle.getPrice()));

        if(contract instanceof SalesContract){
            SalesContract salesContract = (SalesContract) contract;
            return "SALE|" + common + "|" + String.format("%.2f|%.2f|%.2f|%.2f|%s|%.2f",salesContract.getSalesTaxAmount(),salesContract.getRecordingFee(),salesContract.getProcessingFee(),salesContract.getTotalPrice(),salesContract.isFinance() ? "YES" : "NO", salesContract.getMonthlyPayment());
        }else {
            LeaseContract leaseContract = (LeaseContract) contract;
            return "LEASE|" + common + "|" + String.format("%.2f|%.2f|%.2f|%.2f",leaseContract.getExpectedEndingValue(),leaseContract.getLeaseFee(),leaseContract.getTotalPrice(),leaseContract.getMonthlyPayment());
        }
    }
}
