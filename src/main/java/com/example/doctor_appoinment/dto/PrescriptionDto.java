package com.example.doctor_appoinment.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Data
public class PrescriptionDto{

    private Long id;

    @NotNull(message = "Prescription date is mandatory")
    private LocalDate prescriptionDate;

    @NotBlank(message = "Patient name is mandatory")
    @Size(min = 2, max = 100, message = "Patient name must be between 2 and 100 characters")
    private String patientName;

    @NotNull(message = "Patient age is mandatory")
    @Min(value = 0, message = "Patient age must be at least 0")
    @Max(value = 150, message = "Patient age must be less than or equal to 150")
    private Integer patientAge;

    @NotBlank(message = "Patient gender is mandatory")
    @Pattern(regexp = "^(MALE|FEMALE|OTHER)$", message = "Gender must be MALE, FEMALE or OTHER")
    private String patientGender;

    @Size(max = 1000, message = "Diagnosis cannot exceed 1000 characters")
    private String diagnosis;

    @Size(max = 2000, message = "Medicines cannot exceed 2000 characters")
    private String medicines;

    @Future(message = "Next visit date must be in the future")
    private LocalDate nextVisitDate;

    private LocalDate createdAt;
    private LocalDate updatedAt;
}
