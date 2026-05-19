package com.example.parkingsystem.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.parkingsystem.Entity.ReportEntity;
import com.example.parkingsystem.Repository.ReportRepo;
import java.util.List;
import java.util.Optional;

@Service
public class ReportService {
    
    @Autowired
    private ReportRepo reportRepo;

    public ReportEntity createReport(ReportEntity report) {
        return reportRepo.save(report);
    }

    public List<ReportEntity> getAllReports() {
        return reportRepo.findAll();
    }

    public Optional<ReportEntity> getReportById(Long id) {
        return reportRepo.findById(id);
    }

    public void deleteReport(Long id) {
        reportRepo.deleteById(id);
    }
}
