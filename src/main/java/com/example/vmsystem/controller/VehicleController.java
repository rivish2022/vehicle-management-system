package com.example.vmsystem.controller;

import com.example.vmsystem.model.Vehicle;
import com.example.vmsystem.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    // 1. Get vehicles by service year
    @GetMapping("/year/{year}")
    public List<Vehicle> getVehiclesByYear(@PathVariable int year) {
        return vehicleService.getVehiclesByServiceYear(year);
    }

    // 2. Get vehicle type by serviceId
    @GetMapping("/{id}/type")
    public String getVehicleType(@PathVariable("id") long id) {
        return vehicleService.getVehicleTypeByServiceId(id);
    }

    // 3. Delete vehicles by year
    @DeleteMapping("/year/{year}")
    public String deleteByServiceYear(@PathVariable int year) {
        return vehicleService.deleteByServiceYear(year) + " Deleted successfully";
    }




}
