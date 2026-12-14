package ra.edu.doctorservice.controller;

import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ra.edu.doctorservice.dto.*;
import ra.edu.doctorservice.service.DoctorService;

@RestController @RequestMapping("/api/v1/doctors") @RequiredArgsConstructor
public class DoctorController {
    private final DoctorService service;

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public DoctorResponseDTO create(@Valid @RequestBody DoctorRequestDTO request) { return service.create(request); }

    @GetMapping("/{id}")
    public DoctorResponseDTO get(@PathVariable Long id) { return service.get(id); }

    @GetMapping
    public List<DoctorResponseDTO> getAll() { return service.getAll(); }
}
