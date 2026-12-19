package org.pluralsight.cardealershipapi.services;

import org.pluralsight.cardealershipapi.models.Vehicle;
import org.pluralsight.cardealershipapi.repositories.VehicleRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class VehiclesService {

    private final VehicleRepository vehicleRepository;

    public VehiclesService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    // Get all vehicles
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    // Find a vehicle by VIN
    public Vehicle getVehicleByVin(String vin) {
        return vehicleRepository.findById(vin).orElse(null);
    }

    // Search vehicles using different filters
    public List<Vehicle> searchVehicles(
            BigDecimal minPrice,
            BigDecimal maxPrice,
            String make,
            String model,
            Integer minYear,
            Integer maxYear,
            String color,
            Integer minMiles,
            Integer maxMiles,
            String type) {

        List<Vehicle> vehicles = vehicleRepository.findAll();
        List<Vehicle> results = new ArrayList<>();

        for (Vehicle vehicle : vehicles) {

            if (minPrice != null &&
                    vehicle.getPrice().compareTo(minPrice) < 0) {
                continue;
            }

            if (maxPrice != null &&
                    vehicle.getPrice().compareTo(maxPrice) > 0) {
                continue;
            }

            if (make != null &&
                    !vehicle.getMake().equalsIgnoreCase(make)) {
                continue;
            }

            if (model != null &&
                    !vehicle.getModel().equalsIgnoreCase(model)) {
                continue;
            }

            if (minYear != null &&
                    vehicle.getModelYear() < minYear) {
                continue;
            }

            if (maxYear != null &&
                    vehicle.getModelYear() > maxYear) {
                continue;
            }

            if (color != null &&
                    !vehicle.getColor().equalsIgnoreCase(color)) {
                continue;
            }

            if (minMiles != null &&
                    vehicle.getMileage() < minMiles) {
                continue;
            }

            if (maxMiles != null &&
                    vehicle.getMileage() > maxMiles) {
                continue;
            }

            if (type != null &&
                    !vehicle.getVehicleType().equalsIgnoreCase(type)) {
                continue;
            }

            results.add(vehicle);
        }

        return results;
    }

    // Add a new vehicle
    public Vehicle addVehicle(Vehicle vehicle) {

        if (vehicleRepository.existsById(vehicle.getVin())) {
            throw new IllegalArgumentException("Vehicle already exists.");
        }

        return vehicleRepository.save(vehicle);
    }

    // Update an existing vehicle
    public Vehicle updateVehicle(String vin, Vehicle updatedVehicle) {

        Vehicle existingVehicle = getVehicleByVin(vin);

        if (existingVehicle == null) {
            return null;
        }

        existingVehicle.setModelYear(updatedVehicle.getModelYear());
        existingVehicle.setMake(updatedVehicle.getMake());
        existingVehicle.setModel(updatedVehicle.getModel());
        existingVehicle.setVehicleType(updatedVehicle.getVehicleType());
        existingVehicle.setColor(updatedVehicle.getColor());
        existingVehicle.setMileage(updatedVehicle.getMileage());
        existingVehicle.setPrice(updatedVehicle.getPrice());
        existingVehicle.setSold(updatedVehicle.isSold());

        return vehicleRepository.save(existingVehicle);
    }

    // Delete a vehicle
    public boolean deleteVehicle(String vin) {

        if (!vehicleRepository.existsById(vin)) {
            return false;
        }

        vehicleRepository.deleteById(vin);
        return true;
    }
}
