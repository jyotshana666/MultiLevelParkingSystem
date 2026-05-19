package com.example.parkingsystem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.parkingsystem.Entity.ReportEntity;

@Repository
public interface ReportRepo extends JpaRepository<ReportEntity, Long> {
    
}