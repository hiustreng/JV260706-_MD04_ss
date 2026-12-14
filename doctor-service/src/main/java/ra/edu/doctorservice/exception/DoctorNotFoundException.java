package ra.edu.doctorservice.exception;

public class DoctorNotFoundException extends RuntimeException {
    public DoctorNotFoundException(Long id) { super("Không tìm thấy bác sĩ với ID " + id + "."); }
}
