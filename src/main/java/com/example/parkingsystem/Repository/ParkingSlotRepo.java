package com.example.parkingsystem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.example.parkingsystem.Entity.ParkingSlotEntity;
import com.example.parkingsystem.Entity.VechicleEntity;
import java.util.List;
import java.util.Optional;

@Repository
public interface ParkingSlotRepo extends JpaRepository<ParkingSlotEntity, Long> {
    @Query("SELECT p FROM ParkingSlotEntity p WHERE p.slot_status = 'AVAILABLE' AND LOWER(p.slot_type) = LOWER(?1)")
    List<ParkingSlotEntity> findAvailableSlotsByType(String slotType);

    Optional<ParkingSlotEntity> findByCurrentVehicle(VechicleEntity currentVehicle);
    
    @Query("SELECT p FROM ParkingSlotEntity p WHERE p.slot_number = ?1")
    Optional<ParkingSlotEntity> findBySlotNumber(String slotNumber);
}