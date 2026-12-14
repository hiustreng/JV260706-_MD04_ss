package ra.edu.patientservice.exception;

public class PatientNotFoundException extends RuntimeException {
    public PatientNotFoundException(Long id) { super("Không tìm thấy bệnh nhân với ID " + id + "."); }
}
