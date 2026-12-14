package ra.edu.patientservice.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ra.edu.patientservice.dto.*;
import ra.edu.patientservice.entity.Patient;
import ra.edu.patientservice.exception.PatientNotFoundException;
import ra.edu.patientservice.repository.PatientRepository;

@Service @RequiredArgsConstructor @Transactional
public class PatientService {
    private final PatientRepository repository;

    public PatientResponseDTO create(PatientRequestDTO request) {
        Patient patient = new Patient(request.fullName(), request.dateOfBirth(), request.gender(), request.phoneNumber(), request.address(), request.medicalHistory());
        if (request.id() != null) patient.setId(request.id());
        return toDto(repository.save(patient));
    }

    @Transactional(readOnly = true)
    public PatientResponseDTO get(Long id) { return toDto(repository.findById(id).orElseThrow(() -> new PatientNotFoundException(id))); }

    @Transactional(readOnly = true)
    public List<PatientResponseDTO> getAll() { return repository.findAll().stream().map(this::toDto).toList(); }

    private PatientResponseDTO toDto(Patient p) {
        return new PatientResponseDTO(p.getId(), p.getFullName(), p.getDateOfBirth(), p.getGender(), p.getPhoneNumber(), p.getAddress(), p.getMedicalHistory());
    }
}
