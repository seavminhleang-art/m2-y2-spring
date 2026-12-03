package kh.edu.istad.api_mvc.mvc.exception;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
@Getter
@Setter
@AllArgsConstructor
@Builder

public class RestErrorException<T> {
    private String message ;
    private String status;
    private T details;
    private Instant timestamp;
}
