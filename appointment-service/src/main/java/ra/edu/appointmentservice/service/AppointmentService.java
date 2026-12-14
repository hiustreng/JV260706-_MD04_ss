package ra.edu.appointmentservice.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.HttpStatusCodeException;
import ra.edu.appointmentservice.dto.*;
import ra.edu.appointmentservice.entity.Appointment;
import ra.edu.appointmentservice.exception.*;
import ra.edu.appointmentservice.repository.AppointmentRepository;

@Service @RequiredArgsConstructor @Transactional
public class AppointmentService {
    private final AppointmentRepository repository;
    private final RestTemplate restTemplate;

    public AppointmentResponseDTO create(AppointmentRequestDTO request) {
        verifyExists("patient-service", "/api/v1/patients/", request.patientId(), "Bệnh nhân");
        verifyExists("doctor-service", "/api/v1/doctors/", request.doctorId(), "Bác sĩ");
        return toDto(repository.save(new Appointment(request.patientId(), request.doctorId(), request.appointmentDate(), request.reason())));
    }

    private void verifyExists(String service, String path, Long id, String label) {
        try {
            restTemplate.getForObject("http://" + service + path + id, Object.class);
        } catch (HttpStatusCodeException ex) {
            HttpStatusCode status = ex.getStatusCode();
            if (status.value() == 404) throw new ReferencedResourceNotFoundException(label + " với ID " + id + " không tồn tại.");
            throw new ServiceUnavailableException("Không thể xác minh " + label + " lúc này.", ex);
        } catch (RestClientException ex) {
            throw new ServiceUnavailableException("Không thể kết nối tới " + service + " qua Eureka.", ex);
        }
    }

    @Transactional(readOnly = true)
    public AppointmentResponseDTO get(Long id) { return toDto(repository.findById(id).orElseThrow(() -> new AppointmentNotFoundException(id))); }

    @Transactional(readOnly = true)
    public List<AppointmentResponseDTO> getAll() { return repository.findAll().stream().map(this::toDto).toList(); }

    private AppointmentResponseDTO toDto(Appointment a) {
        return new AppointmentResponseDTO(a.getId(), a.getPatientId(), a.getDoctorId(), a.getAppointmentDate(), a.getReason(), a.getStatus());
    }
}
