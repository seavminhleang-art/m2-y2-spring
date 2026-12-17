package kh.edu.istad.stockms.mvc.service.impl;

import kh.edu.istad.stockms.mvc.dto.ProductResponse;
import kh.edu.istad.stockms.mvc.mapper.ProductMapper;
import kh.edu.istad.stockms.mvc.repository.ProductsRepository;
import kh.edu.istad.stockms.mvc.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductsRepository productsRepository;
    private final ProductMapper productMapper;
    @Override
    public List<ProductResponse> findAvailableProducts(Integer qty) {

        if (qty < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Quantity cannot be negative");
        }

        return productsRepository.findProductsByIsActive(true, qty)
                .stream()
                .map(productMapper::fromProductResponseToProduct)
                .toList();
    }
}

