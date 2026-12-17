package kh.edu.istad.stockms.mvc.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record CreateUserRequest(
        @NotBlank
        @Size(min = 5, max = 40)
        String name ,
        @NotBlank
        @Positive
        @Size(min = 12,max = 50)
        String password
) {
}
