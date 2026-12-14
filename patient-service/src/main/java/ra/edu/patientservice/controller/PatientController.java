package ra.edu.patientservice.controller;

import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ra.edu.patientservice.dto.*;
import ra.edu.patientservice.service.PatientService;

@RestController @RequestMapping("/api/v1/patients") @RequiredArgsConstructor
public class PatientController {
    private final PatientService service;

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public PatientResponseDTO create(@Valid @RequestBody PatientRequestDTO request) { return service.create(request); }

    @GetMapping("/{id}")
    public PatientResponseDTO get(@PathVariable Long id) { return service.get(id); }

    @GetMapping
    public List<PatientResponseDTO> getAll() { return service.getAll(); }
}
