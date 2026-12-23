
package com.example.vehicle_management.service;

import com.example.vehicle_management.entity.Vehicle;
import com.example.vehicle_management.Repository.VehicleRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class vehicleService {

    private final VehicleRepository vehicleRepository;

    public vehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    // Get all vehicles
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    // Add a new vehicle
    public Vehicle addVehicle(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }
}

