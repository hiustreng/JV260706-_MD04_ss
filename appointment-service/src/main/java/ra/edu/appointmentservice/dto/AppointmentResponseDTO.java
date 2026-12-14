package ra.edu.appointmentservice.dto;

import java.time.LocalDateTime;

public record AppointmentResponseDTO(Long id, Long patientId, Long doctorId, LocalDateTime appointmentDate, String reason, String status) {}
