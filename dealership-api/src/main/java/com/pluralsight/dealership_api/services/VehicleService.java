package com.pluralsight.dealership_api.services;

import java.math.BigDecimal;
import com.pluralsight.dealership_api.models.Vehicle;
import com.pluralsight.dealership_api.repositories.VehicleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }
    public Vehicle getVehicleByVin(String vin) {
        return vehicleRepository.findById(vin).orElse(null);
    }

    public Vehicle addVehicle(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    public Vehicle updateVehicle(String vin, Vehicle vehicle) {
        vehicle.setVin(vin);
        return vehicleRepository.save(vehicle);
    }

    public void deleteVehicle(String vin) {
        vehicleRepository.deleteById(vin);
    }
    public List<Vehicle> getVehiclesByPrice(BigDecimal min, BigDecimal max) {
        return vehicleRepository.findByPriceBetween(min, max);
    }

    public List<Vehicle> getVehiclesByMakeAndModel(String make, String model) {
        return vehicleRepository.findByMakeAndModel(make, model);
    }

    public List<Vehicle> getVehiclesByYear(Integer min, Integer max) {
        return vehicleRepository.findByYearBetween(min, max);
    }

    public List<Vehicle> getVehiclesByColor(String color) {
        return vehicleRepository.findByColor(color);
    }

    public List<Vehicle> getVehiclesByMileage(Integer min, Integer max) {
        return vehicleRepository.findByMileageBetween(min, max);
    }

    public List<Vehicle> getVehiclesByType(String type) {
        return vehicleRepository.findByVehicleType(type);
    }
}
