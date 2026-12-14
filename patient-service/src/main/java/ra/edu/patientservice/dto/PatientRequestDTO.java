package ra.edu.patientservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import java.time.LocalDate;

public record PatientRequestDTO(
        @Positive Long id,
        @NotBlank(message = "Họ tên bệnh nhân không được để trống") String fullName,
        LocalDate dateOfBirth,
        String gender,
        String phoneNumber,
        @NotBlank(message = "Địa chỉ không được để trống") String address,
        String medicalHistory) {}
