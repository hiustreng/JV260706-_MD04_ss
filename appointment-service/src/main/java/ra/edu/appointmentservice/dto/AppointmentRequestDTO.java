package ra.edu.appointmentservice.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.time.LocalDateTime;

public record AppointmentRequestDTO(
        @NotNull(message = "Patient ID là bắt buộc") @Positive(message = "Patient ID phải lớn hơn 0") Long patientId,
        @NotNull(message = "Doctor ID là bắt buộc") @Positive(message = "Doctor ID phải lớn hơn 0") Long doctorId,
        @NotNull(message = "Thời gian khám là bắt buộc") @Future(message = "Thời gian khám phải ở tương lai") LocalDateTime appointmentDate,
        @NotBlank(message = "Lý do khám không được để trống") String reason) {}
