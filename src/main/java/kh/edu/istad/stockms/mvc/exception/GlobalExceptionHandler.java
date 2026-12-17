package kh.edu.istad.stockms.mvc.exception;

import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidationException (MethodArgumentNotValidException e) {
        List<Map<String,Object>> errors =new ArrayList<>();
        e.getFieldErrors().forEach(fieldError -> {
            Map<String,Object> map = new HashMap<>();
            map.put("field",fieldError.getField()) ;
            map.put("reason",fieldError.getDefaultMessage());
            errors.add(map);
        });
        ProblemDetail pd = ProblemDetail.forStatusAndDetail(
                e.getStatusCode(),
                "Request content is invalid"
        );
        pd.setProperty("error",errors);
        return pd;
    }
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<?> handleResponseStatusException (ResponseStatusException e) {

        RestErrorException<?> response = RestErrorException.builder()
                .message("Business logic error , please check")
                .status(String.valueOf(e.getStatusCode().value()))
                .timestamp(Instant.from(LocalDate.now()))
                .details(e.getReason())

                .build();
        return  ResponseEntity.status(e.getStatusCode()) .body(response) ;

    }
}
