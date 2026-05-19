package com.example.parkingsystem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.example.parkingsystem.Entity.VechicleEntity;
import java.util.Optional;

@Repository
public interface VechicleRepo extends JpaRepository<VechicleEntity, Long> {
    @Query("SELECT v FROM VechicleEntity v WHERE v.vehicle_number = ?1")
    Optional<VechicleEntity> findByVehicleNumber(String vehicleNumber);
}