package com.example.doctor_appoinment.service;
import com.example.doctor_appoinment.dto.PrescriptionDto;
import com.example.doctor_appoinment.model.Prescription;
import com.example.doctor_appoinment.repository.PrescriptionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;

    public PrescriptionService(PrescriptionRepository prescriptionRepository) {
        this.prescriptionRepository = prescriptionRepository;
    }

    public PrescriptionDto createPrescription(PrescriptionDto PrescriptionDto) {
        Prescription prescription = convertToEntity(PrescriptionDto);
        Prescription saved = prescriptionRepository.save(prescription);
        return convertToDTO(saved);
    }

    public List<PrescriptionDto> getAllPrescriptions() {
        return prescriptionRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public PrescriptionDto getPrescriptionById(Long id) {
        Prescription prescription = prescriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Prescription not found"));
        return convertToDTO(prescription);
    }

    public PrescriptionDto updatePrescription(Long id, PrescriptionDto PrescriptionDto) {
        Prescription existing = prescriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Prescription not found"));

        // Update fields
        existing.setPrescriptionDate(PrescriptionDto.getPrescriptionDate());
        existing.setPatientName(PrescriptionDto.getPatientName());
        existing.setPatientAge(PrescriptionDto.getPatientAge());
        existing.setPatientGender(PrescriptionDto.getPatientGender());
        existing.setDiagnosis(PrescriptionDto.getDiagnosis());
        existing.setMedicines(PrescriptionDto.getMedicines());
        existing.setNextVisitDate(PrescriptionDto.getNextVisitDate());

        Prescription updated = prescriptionRepository.save(existing);
        return convertToDTO(updated);
    }

    public void deletePrescription(Long id) {
        prescriptionRepository.deleteById(id);
    }

    public List<PrescriptionDto> searchByPatientName(String patientName) {
        return prescriptionRepository.findByPatientNameContainingIgnoreCase(patientName)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Conversion methods
    private Prescription convertToEntity(PrescriptionDto dto) {
        Prescription entity = new Prescription();
        entity.setPrescriptionDate(dto.getPrescriptionDate());
        entity.setPatientName(dto.getPatientName());
        entity.setPatientAge(dto.getPatientAge());
        entity.setPatientGender(dto.getPatientGender());
        entity.setDiagnosis(dto.getDiagnosis());
        entity.setMedicines(dto.getMedicines());
        entity.setNextVisitDate(dto.getNextVisitDate());
        return entity;
    }

    private PrescriptionDto convertToDTO(Prescription entity) {
        PrescriptionDto dto = new PrescriptionDto();
        dto.setId(entity.getId());
        dto.setPrescriptionDate(entity.getPrescriptionDate());
        dto.setPatientName(entity.getPatientName());
        dto.setPatientAge(entity.getPatientAge());
        dto.setPatientGender(entity.getPatientGender());
        dto.setDiagnosis(entity.getDiagnosis());
        dto.setMedicines(entity.getMedicines());
        dto.setNextVisitDate(entity.getNextVisitDate());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());
        return dto;
    }
}
