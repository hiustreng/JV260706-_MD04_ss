package ra.edu.appointmentservice.exception;

import java.time.Instant;
import java.util.stream.Collectors;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler({AppointmentNotFoundException.class, ReferencedResourceNotFoundException.class})
    public ResponseEntity<ApiResponseError> notFound(RuntimeException ex) { return error(HttpStatus.NOT_FOUND, ex.getMessage()); }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponseError> validation(MethodArgumentNotValidException ex) {
        String message = ex.getBindingResult().getFieldErrors().stream().map(e -> e.getDefaultMessage()).collect(Collectors.joining("; "));
        return error(HttpStatus.BAD_REQUEST, message);
    }

    @ExceptionHandler(ServiceUnavailableException.class)
    public ResponseEntity<ApiResponseError> unavailable(ServiceUnavailableException ex) { return error(HttpStatus.SERVICE_UNAVAILABLE, ex.getMessage()); }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiResponseError> conflict(DataIntegrityViolationException ex) { return error(HttpStatus.CONFLICT, "Dữ liệu lịch khám không hợp lệ."); }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponseError> unexpected(Exception ex) { return error(HttpStatus.INTERNAL_SERVER_ERROR, "Đã xảy ra lỗi nội bộ."); }

    private ResponseEntity<ApiResponseError> error(HttpStatus status, String message) {
        return ResponseEntity.status(status).body(new ApiResponseError(Instant.now(), status.value(), status.getReasonPhrase(), message));
    }
}
