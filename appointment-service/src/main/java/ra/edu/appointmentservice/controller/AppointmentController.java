package ra.edu.appointmentservice.controller;

import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ra.edu.appointmentservice.dto.*;
import ra.edu.appointmentservice.service.AppointmentService;

@RestController @RequestMapping("/api/v1/appointments") @RequiredArgsConstructor
public class AppointmentController {
    private final AppointmentService service;

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public AppointmentResponseDTO create(@Valid @RequestBody AppointmentRequestDTO request) { return service.create(request); }

    @GetMapping("/{id}")
    public AppointmentResponseDTO get(@PathVariable Long id) { return service.get(id); }

    @GetMapping
    public List<AppointmentResponseDTO> getAll() { return service.getAll(); }
}
