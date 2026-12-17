package kh.edu.istad.stockms.mvc.dto;

import java.math.BigDecimal;

public record ProductResponse(
        String name ,
        BigDecimal price ,
        Integer qty,
        String description,
        Boolean isAvailable
) {
}
