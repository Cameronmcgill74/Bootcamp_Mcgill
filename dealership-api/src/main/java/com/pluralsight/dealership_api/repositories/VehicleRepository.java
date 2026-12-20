package com.pluralsight.dealership_api.repositories;

import com.pluralsight.dealership_api.models.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, String> {

    List<Vehicle> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);

    List<Vehicle> findByMakeAndModel(String make, String model);

    List<Vehicle> findByYearBetween(Integer minYear, Integer maxYear);

    List<Vehicle> findByColor(String color);

    List<Vehicle> findByMileageBetween(Integer minMileage, Integer maxMileage);

    List<Vehicle> findByVehicleType(String vehicleType);
}
