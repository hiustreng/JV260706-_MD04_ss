package ra.edu.doctorservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DoctorRequestDTO(
        @NotBlank(message = "Tên bác sĩ không được để trống") String name,
        @NotBlank(message = "Chuyên khoa không được để trống") String specialization,
        @NotNull(message = "Số năm kinh nghiệm là bắt buộc") @Min(value = 0, message = "Số năm kinh nghiệm không được âm") Integer experienceYears,
        @NotBlank(message = "Email là bắt buộc") @Email(message = "Email không hợp lệ") String email,
        Boolean status) {}
