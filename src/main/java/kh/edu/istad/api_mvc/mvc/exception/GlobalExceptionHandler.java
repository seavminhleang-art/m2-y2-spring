package kh.edu.istad.api_mvc.mvc.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.time.LocalDate;

public class GlobalExceptionHandler {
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
