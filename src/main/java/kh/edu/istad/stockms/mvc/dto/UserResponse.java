package kh.edu.istad.stockms.mvc.dto;

import java.util.UUID;

public record UserResponse(
        UUID id ,
        String name ,

        String password ,
        Boolean isActive
){
}
