package ra.edu.appointmentservice.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.*;

@Entity
@Table(name = "appointments")
@Getter @Setter @NoArgsConstructor
public class Appointment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private Long patientId;
    @Column(nullable = false)
    private Long doctorId;
    @Column(nullable = false)
    private LocalDateTime appointmentDate;
    @Column(nullable = false, length = 1000)
    private String reason;
    @Column(nullable = false, length = 20)
    private String status = "PENDING";

    public Appointment(Long patientId, Long doctorId, LocalDateTime appointmentDate, String reason) {
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.appointmentDate = appointmentDate;
        this.reason = reason;
    }
}
