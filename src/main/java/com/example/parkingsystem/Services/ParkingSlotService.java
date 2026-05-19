package com.example.parkingsystem.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.parkingsystem.Entity.ParkingSlotEntity;
import com.example.parkingsystem.Entity.VechicleEntity;
import com.example.parkingsystem.Repository.ParkingSlotRepo;
import java.util.List;
import java.util.Optional;

@Service
public class ParkingSlotService {
    
    @Autowired
    private ParkingSlotRepo parkingSlotRepo;

    public ParkingSlotEntity allocateSlot(VechicleEntity vehicle) {
        Optional<ParkingSlotEntity> alreadyParked = parkingSlotRepo.findByCurrentVehicle(vehicle);
        if (alreadyParked.isPresent()) {
            throw new RuntimeException("Vehicle is already parked in slot: " + alreadyParked.get().getSlot_number());
        }

        List<ParkingSlotEntity> availableSlots = parkingSlotRepo.findAvailableSlotsByType(vehicle.getVehicle_type());
        if (availableSlots.isEmpty()) {
            throw new RuntimeException("No available slots for vehicle type: " + vehicle.getVehicle_type());
        }
        
        ParkingSlotEntity allocatedSlot = availableSlots.get(0);
        allocatedSlot.setSlot_status("OCCUPIED");
        allocatedSlot.setEntry_time(java.time.LocalDateTime.now());
        allocatedSlot.setCurrentVehicle(vehicle); 
        
        return parkingSlotRepo.save(allocatedSlot);
    }

    public ParkingSlotEntity releaseSlot(Long slotId) {
        Optional<ParkingSlotEntity> slotOpt = parkingSlotRepo.findById(slotId);
        if (slotOpt.isPresent()) {
            ParkingSlotEntity slot = slotOpt.get();
            slot.setSlot_status("AVAILABLE");
            slot.setEntry_time(null); 
            slot.setExit_time(null);
            slot.setCurrentVehicle(null); 
            return parkingSlotRepo.save(slot);
        }
        throw new RuntimeException("Slot not found");
    }

    public ParkingSlotEntity createParkingSlot(ParkingSlotEntity slot) {
        Optional<ParkingSlotEntity> existingSlot = parkingSlotRepo.findBySlotNumber(slot.getSlot_number());
        if (existingSlot.isPresent() && !existingSlot.get().getSlot_id().equals(slot.getSlot_id())) {
            throw new RuntimeException("Parking slot " + slot.getSlot_number() + " already exists!");
        }
        return parkingSlotRepo.save(slot);
    }

    public List<ParkingSlotEntity> getAllParkingSlots() {
        return parkingSlotRepo.findAll();
    }

    public Optional<ParkingSlotEntity> getParkingSlotById(Long id) {
        return parkingSlotRepo.findById(id);
    }

    public void deleteParkingSlot(Long id) {
        parkingSlotRepo.deleteById(id);
    }
}
