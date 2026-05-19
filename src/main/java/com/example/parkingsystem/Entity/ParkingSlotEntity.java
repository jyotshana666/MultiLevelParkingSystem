package com.example.parkingsystem.Entity;

import java.time.LocalDateTime;
import java.util.List;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "parking_slots")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ParkingSlotEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer slot_id;

    @Column(unique = true, nullable = false)
    private String slot_number;
    
    private Integer floor_number;
    private String slot_type; // e.g., Bike, Car, Truck
    
    private LocalDateTime entry_time;
    private LocalDateTime exit_time;
    
    private String slot_status;

    @OneToOne
    @JoinColumn(name = "vehicle_id")
    private VechicleEntity currentVehicle;

    @OneToMany(mappedBy = "parkingSlot", cascade = CascadeType.ALL)
    private List<ReportEntity> reports;
}