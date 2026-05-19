package com.example.parkingsystem.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.parkingsystem.Entity.FeeEntity;
import com.example.parkingsystem.Repository.FeeRepo;
import java.util.List;
import java.util.Optional;
import java.time.Duration;

@Service
public class FeeService {
    
    @Autowired
    private FeeRepo feeRepo;

    public FeeEntity calculateAndCreateFee(FeeEntity fee, Duration duration) {
        long hours = duration.toHours();
        if (hours == 0) hours = 1;
        
        double ratePerHour = 0.0;
        if ("Bike".equalsIgnoreCase(fee.getVehicle_type())) {
            ratePerHour = 10.0;
        } else if ("Car".equalsIgnoreCase(fee.getVehicle_type())) {
            ratePerHour = 20.0;
        } else if ("Truck".equalsIgnoreCase(fee.getVehicle_type())) {
            ratePerHour = 50.0;
        }

        fee.setFee_amount(ratePerHour * hours);
        return feeRepo.save(fee);
    }

    public FeeEntity createFee(FeeEntity fee) {
        return feeRepo.save(fee);
    }

    public List<FeeEntity> getAllFees() {
        return feeRepo.findAll();
    }

    public Optional<FeeEntity> getFeeById(Long id) {
        return feeRepo.findById(id);
    }

    public void deleteFee(Long id) {
        feeRepo.deleteById(id);
    }
}
