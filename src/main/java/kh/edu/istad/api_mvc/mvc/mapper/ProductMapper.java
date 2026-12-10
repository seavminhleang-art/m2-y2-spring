package kh.edu.istad.api_mvc.mvc.mapper;

import kh.edu.istad.api_mvc.mvc.domain.Products;
import kh.edu.istad.api_mvc.mvc.domain.User;
import kh.edu.istad.api_mvc.mvc.dto.ProductResponse;
import kh.edu.istad.api_mvc.mvc.dto.UserResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductResponse fromProductResponseToProduct(Products products) ;
}
