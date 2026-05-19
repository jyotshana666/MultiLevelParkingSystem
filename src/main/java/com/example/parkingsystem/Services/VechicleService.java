package com.example.parkingsystem.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.parkingsystem.Entity.VechicleEntity;
import com.example.parkingsystem.Repository.VechicleRepo;
import java.util.List;
import java.util.Optional;

@Service
public class VechicleService {
    
    @Autowired
    private VechicleRepo vechicleRepo;

    public VechicleEntity registerVehicle(VechicleEntity vehicle) {
        Optional<VechicleEntity> existingVehicle = vechicleRepo.findByVehicleNumber(vehicle.getVehicle_number());
        if (existingVehicle.isPresent()) {
            throw new RuntimeException("Vehicle already registered with number: " + vehicle.getVehicle_number());
        }
        return vechicleRepo.save(vehicle);
    }

    public List<VechicleEntity> getAllVehicles() {
        return vechicleRepo.findAll();
    }

    public Optional<VechicleEntity> getVehicleById(Long id) {
        return vechicleRepo.findById(id);
    }

    public void deleteVehicle(Long id) {
        vechicleRepo.deleteById(id);
    }
}
