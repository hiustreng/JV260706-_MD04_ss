package ra.edu.doctorservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.edu.doctorservice.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {}
