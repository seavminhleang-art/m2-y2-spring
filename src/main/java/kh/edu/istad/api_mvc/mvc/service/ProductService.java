package kh.edu.istad.api_mvc.mvc.service;

import kh.edu.istad.api_mvc.mvc.dto.ProductResponse;

import java.util.List;

public interface ProductService {
    List<ProductResponse> findAvailableProducts(Integer qty);
}
