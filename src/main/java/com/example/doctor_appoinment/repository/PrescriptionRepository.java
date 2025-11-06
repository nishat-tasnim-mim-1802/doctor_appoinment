package com.example.doctor_appoinment.repository;

import com.example.doctor_appoinment.model.Prescription;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {
    List<Prescription> findByPatientNameContainingIgnoreCase(String patientName);
}