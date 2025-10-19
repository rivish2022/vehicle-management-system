package com.example.vmsystem.service.Impl;

import com.example.vmsystem.model.Vehicle;
import com.example.vmsystem.repository.VehicleRepository;
import com.example.vmsystem.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleServiceImpl implements VehicleService {

    @Autowired
    private VehicleRepository vehicleRepository;

    @Override
    public List<Vehicle> getVehiclesByServiceYear(int year) {
        return vehicleRepository.findByServiceYear(year);
    }

    @Override
    public String getVehicleTypeByServiceId(long serviceId) {
        String type = vehicleRepository.findVehicleTypeByServiceId(serviceId);
        return type != null ? type : "Vehicle not found";
    }

    @Override
    public String deleteByServiceYear(int year) {
        List<Vehicle> vehicles = vehicleRepository.findByServiceYear(year);
        if (vehicles.isEmpty()) {
            return "No vehicles found for year " + year;
        }
        vehicleRepository.deleteAll(vehicles);  // safer deletion
        return "Deleted " + vehicles.size() + " vehicle(s) from year " + year;
    }

}

