package com.pluralsight.dealership_api.controllers.controllers;

import com.pluralsight.dealership_api.services.VehicleService;

import com.pluralsight.dealership_api.models.Vehicle;
import com.pluralsight.dealership_api.repositories.VehicleRepository;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/vehicles")

public class VehiclesController {

    private final VehicleRepository vehicleRepository;
    private final VehicleService vehicleService;

    public VehiclesController(VehicleRepository vehicleRepository,
                              VehicleService vehicleService) {
        this.vehicleRepository = vehicleRepository;
        this.vehicleService = vehicleService;
    }
    @GetMapping
    public List<Vehicle> getAllVehicles() {
        return vehicleService.getAllVehicles();
    }
    @GetMapping("/{vin}")
    public Vehicle getVehicleByVin(@PathVariable("vin") String vin) {
        return vehicleService.getVehicleByVin(vin);
    }
    @PostMapping
    public Vehicle addVehicle(@RequestBody Vehicle vehicle) {
        return vehicleService.addVehicle(vehicle);
    }
    @PutMapping("/{vin}")
    public Vehicle updateVehicle(@PathVariable("vin") String vin, @RequestBody Vehicle vehicle) {
        vehicle.setVin(vin);
        return vehicleService.updateVehicle(vin, vehicle);
    }
    @DeleteMapping("/{vin}")
    public void deleteVehicle(@PathVariable("vin") String vin) {
        vehicleService.deleteVehicle(vin);
    }
    @GetMapping("/price")
    public List<Vehicle> getVehiclesByPrice(
            @RequestParam("min") BigDecimal min,
            @RequestParam("max") BigDecimal max) {

        return vehicleService.getVehiclesByPrice(min, max);
    }
    @GetMapping("/make-model")
    public List<Vehicle> getVehiclesByMakeAndModel(
            @RequestParam("make") String make,
            @RequestParam("model") String model) {

        return vehicleService.getVehiclesByMakeAndModel(make, model);
    }
    @GetMapping("/year")
    public List<Vehicle> getVehiclesByYear(
            @RequestParam("min") Integer min,
            @RequestParam("max") Integer max) {

        return vehicleService.getVehiclesByYear(min, max);
    }
    @GetMapping("/color")
    public List<Vehicle> getVehiclesByColor(
            @RequestParam("color") String color) {

        return vehicleService.getVehiclesByColor(color);
    }
    @GetMapping("/mileage")
    public List<Vehicle> getVehiclesByMileage(
            @RequestParam("min") Integer min,
            @RequestParam("max") Integer max) {

        return vehicleService.getVehiclesByMileage(min, max);

    }
    @GetMapping("/type")
    public List<Vehicle> getVehiclesByType(
            @RequestParam("type") String type) {

        return vehicleService.getVehiclesByType(type);
    }
}
