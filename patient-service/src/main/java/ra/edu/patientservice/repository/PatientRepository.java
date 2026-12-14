package ra.edu.patientservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.edu.patientservice.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long> {}
