package com.example.doctor_appoinment.controller;

import com.example.doctor_appoinment.dto.PrescriptionDto;
import com.example.doctor_appoinment.service.PrescriptionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/prescriptions")


public class PrescrptionController {

    private final PrescriptionService prescriptionService;

    public PrescrptionController(PrescriptionService prescriptionService) {
        this.prescriptionService = prescriptionService;
    }

    @PostMapping
    public ResponseEntity<PrescriptionDto> createPrescription (@Valid @RequestBody PrescriptionDto PrescriptionDto) {
        PrescriptionDto saved = prescriptionService.createPrescription(PrescriptionDto);
        return ResponseEntity.ok(saved);
    }

    @GetMapping
    public ResponseEntity<List<PrescriptionDto>> getAllPrescriptions() {
        List<PrescriptionDto> prescriptions = prescriptionService.getAllPrescriptions();
        return ResponseEntity.ok(prescriptions);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PrescriptionDto> getPrescriptionById(@PathVariable Long id) {
        PrescriptionDto prescription = prescriptionService.getPrescriptionById(id);
        return ResponseEntity.ok(prescription);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PrescriptionDto> updatePrescription(
            @PathVariable Long id,
            @Valid @RequestBody PrescriptionDto PrescriptionDto) {
        PrescriptionDto updated = prescriptionService.updatePrescription(id, PrescriptionDto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePrescription(@PathVariable Long id) {
        prescriptionService.deletePrescription(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<PrescriptionDto>> searchByPatientName(
            @RequestParam String patientName) {
        List<PrescriptionDto> prescriptions = prescriptionService.searchByPatientName(patientName);
        return ResponseEntity.ok(prescriptions);
    }
}
