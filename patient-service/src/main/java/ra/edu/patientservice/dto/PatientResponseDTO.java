package ra.edu.patientservice.dto;

import java.time.LocalDate;

public record PatientResponseDTO(Long id, String fullName, LocalDate dateOfBirth, String gender,
                                String phoneNumber, String address, String medicalHistory) {}
