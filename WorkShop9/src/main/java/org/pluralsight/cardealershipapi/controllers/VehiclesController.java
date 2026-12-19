package org.pluralsight.cardealershipapi.controllers;

import org.pluralsight.cardealershipapi.models.Vehicle;
import org.pluralsight.cardealershipapi.services.VehiclesService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.dao.DataIntegrityViolationException;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehiclesController {

    private final VehiclesService vehiclesService;

    public VehiclesController(VehiclesService vehiclesService) {
        this.vehiclesService = vehiclesService;
    }

    // Get all vehicles or search using filters
    @GetMapping
    public List<Vehicle> getVehicles(
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(required = false) String make,
            @RequestParam(required = false) String model,
            @RequestParam(required = false) Integer minYear,
            @RequestParam(required = false) Integer maxYear,
            @RequestParam(required = false) String color,
            @RequestParam(required = false) Integer minMiles,
            @RequestParam(required = false) Integer maxMiles,
            @RequestParam(required = false) String type) {

        return vehiclesService.searchVehicles(
                minPrice, maxPrice, make, model,
                minYear, maxYear, color,
                minMiles, maxMiles, type);
    }

    // Get a vehicle by VIN
    @GetMapping("/{vin}")
    public ResponseEntity<Vehicle> getVehicleByVin(
            @PathVariable String vin) {

        Vehicle vehicle = vehiclesService.getVehicleByVin(vin);

        if (vehicle == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(vehicle);
    }

    // Add a new vehicle
    @PostMapping
    public ResponseEntity<?> addVehicle(@RequestBody Vehicle vehicle) {

        try {
            Vehicle newVehicle = vehiclesService.addVehicle(vehicle);
            return ResponseEntity.status(201).body(newVehicle);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Update an existing vehicle
    @PutMapping("/{vin}")
    public ResponseEntity<Vehicle> updateVehicle(
            @PathVariable String vin,
            @RequestBody Vehicle vehicle) {

        Vehicle updatedVehicle = vehiclesService.updateVehicle(vin, vehicle);

        if (updatedVehicle == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updatedVehicle);
    }

    // Delete a vehicle
    @DeleteMapping("/{vin}")
    public ResponseEntity<?> deleteVehicle(@PathVariable String vin) {

        try {
            boolean deleted = vehiclesService.deleteVehicle(vin);

            if (!deleted) {
                return ResponseEntity.notFound().build();
            }

            return ResponseEntity.noContent().build();

        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.status(409)
                    .body("Vehicle cannot be deleted because it is linked to other records.");
        }
    }
}