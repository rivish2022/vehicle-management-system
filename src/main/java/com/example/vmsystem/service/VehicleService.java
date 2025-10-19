package com.example.vmsystem.service;

import com.example.vmsystem.model.Vehicle;
import java.util.List;

public interface VehicleService {

    List<Vehicle> getVehiclesByServiceYear(int year);

    String getVehicleTypeByServiceId(long serviceId);

    String deleteByServiceYear(int year);
}
