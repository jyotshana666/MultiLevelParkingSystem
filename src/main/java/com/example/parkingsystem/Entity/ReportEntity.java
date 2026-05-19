package com.example.parkingsystem.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "reports")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReportEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer report_id;
    private String slot_number;
    private LocalDateTime entry_time;
    private LocalDateTime exit_time;
    private String slot_status;

    @ManyToOne
    @JoinColumn(name = "vehicle_id")
    private VechicleEntity vehicle;

    @ManyToOne
    @JoinColumn(name = "slot_id")
    private ParkingSlotEntity parkingSlot;

    @OneToOne
    @JoinColumn(name = "fee_id")
    private FeeEntity fee;
}