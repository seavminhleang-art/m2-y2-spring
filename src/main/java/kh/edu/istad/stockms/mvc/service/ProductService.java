package kh.edu.istad.stockms.mvc.service;

import kh.edu.istad.stockms.mvc.dto.ProductResponse;

import java.util.List;

public interface ProductService {
    List<ProductResponse> findAvailableProducts(Integer qty);
}
