package com.example.vmsystem.repository;

import com.example.vmsystem.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    // 1. Get vehicles by service year
    List<Vehicle> findByServiceYear(int serviceYear);

    // 2. Get only vehicle type by serviceId
    @Query("SELECT v.vehicleType FROM Vehicle v WHERE v.serviceId = :serviceId")
    String findVehicleTypeByServiceId(@Param("serviceId") Long serviceId);

    // 3. Delete all vehicles for a specific year
    void deleteByServiceYear(int serviceYear);
}
