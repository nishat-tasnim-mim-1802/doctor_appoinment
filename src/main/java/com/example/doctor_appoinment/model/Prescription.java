package com.example.doctor_appoinment.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "prescriptions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Prescription date is mandatory")
    @Column(name = "prescription_date", nullable = false)
    private LocalDate prescriptionDate;

    @NotBlank(message = "Patient name is mandatory")
    @Size(min = 2, max = 100, message = "Patient name must be between 2 and 100 characters")
    @Column(name = "patient_name", nullable = false)
    private String patientName;

    @NotNull(message = "Patient age is mandatory")
    @Min(value = 0, message = "Patient age must be at least 0")
    @Max(value = 150, message = "Patient age must be less than or equal to 150")
    @Column(name = "patient_age", nullable = false)
    private Integer patientAge;

    @NotBlank(message = "Patient gender is mandatory")
    @Pattern(regexp = "^(MALE|FEMALE|OTHER)$", message = "Gender must be MALE, FEMALE or OTHER")
    @Column(name = "patient_gender", nullable = false)
    private String patientGender;

    @Size(max = 1000, message = "Diagnosis cannot exceed 1000 characters")
    @Column(name = "diagnosis", length = 1000)
    private String diagnosis;

    @Size(max = 2000, message = "Medicines cannot exceed 2000 characters")
    @Column(name = "medicines", length = 2000)
    private String medicines;

    @Future(message = "Next visit date must be in the future")
    @Column(name = "next_visit_date")
    private LocalDate nextVisitDate;

    @Column(name = "created_at")
    @Builder.Default
    private LocalDate createdAt = LocalDate.now();

    @Column(name = "updated_at")
    @Builder.Default
    private LocalDate updatedAt = LocalDate.now();

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDate.now();
    }
}