package kh.edu.istad.stockms.exception;

import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidationException(
            MethodArgumentNotValidException e
    ) {
        List<Map<String, Object>> errors = new ArrayList<>();
        e.getFieldErrors().forEach((fieldError) -> {
            Map<String, Object> map = new HashMap<>();
            map.put("fieldErrors", fieldError.getField());
            map.put("reason", fieldError.getDefaultMessage());
            errors.add(map);
        });

        ProblemDetail pd = ProblemDetail.forStatusAndDetail(
                e.getStatusCode(), "Request content is invalid"
        );
        pd.setProperty("errors", errors);
        return pd;
    }
    @ExceptionHandler(ResponseStatusException.class)

        public ResponseEntity<?> handleResponseStatusException(ResponseStatusException e) {
          RestErrorResponse response = RestErrorResponse.builder()
                  .message("Business Logic Error, Please Check")
                  .status(e.getStatusCode().value()).timestamp(LocalDateTime.now())
                  .details(e.getReason())
                  .build();
        return ResponseEntity.status(e.getStatusCode()).body(response);
    }
}
