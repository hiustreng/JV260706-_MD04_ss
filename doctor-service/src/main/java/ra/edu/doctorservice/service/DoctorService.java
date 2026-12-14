package ra.edu.doctorservice.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ra.edu.doctorservice.dto.*;
import ra.edu.doctorservice.entity.Doctor;
import ra.edu.doctorservice.exception.DoctorNotFoundException;
import ra.edu.doctorservice.repository.DoctorRepository;

@Service @RequiredArgsConstructor @Transactional
public class DoctorService {
    private final DoctorRepository repository;

    public DoctorResponseDTO create(DoctorRequestDTO request) {
        return toDto(repository.save(new Doctor(request.name(), request.specialization(), request.experienceYears(), request.email(), request.status())));
    }

    @Transactional(readOnly = true)
    public DoctorResponseDTO get(Long id) { return toDto(repository.findById(id).orElseThrow(() -> new DoctorNotFoundException(id))); }

    @Transactional(readOnly = true)
    public List<DoctorResponseDTO> getAll() { return repository.findAll().stream().map(this::toDto).toList(); }

    private DoctorResponseDTO toDto(Doctor d) { return new DoctorResponseDTO(d.getId(), d.getName(), d.getSpecialization()); }
}
