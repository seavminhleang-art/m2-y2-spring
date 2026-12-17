package kh.edu.istad.stockms.mvc.mapper;

import kh.edu.istad.stockms.mvc.domain.Products;
import kh.edu.istad.stockms.mvc.dto.ProductResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductResponse fromProductResponseToProduct(Products products) ;
}
