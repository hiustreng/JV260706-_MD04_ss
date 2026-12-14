package ra.edu.appointmentservice.exception;

import java.time.Instant;

public record ApiResponseError(Instant timestamp, int status, String error, String message) {}
