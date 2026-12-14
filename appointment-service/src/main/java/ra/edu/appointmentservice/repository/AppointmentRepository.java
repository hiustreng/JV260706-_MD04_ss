package ra.edu.appointmentservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.edu.appointmentservice.entity.Appointment;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {}
