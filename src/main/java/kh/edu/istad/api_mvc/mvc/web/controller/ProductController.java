package kh.edu.istad.api_mvc.mvc.web.controller;

import kh.edu.istad.api_mvc.mvc.dto.ProductResponse;
import kh.edu.istad.api_mvc.mvc.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/products")
public class ProductController {
    private final ProductService productService;
    @GetMapping("/available")
    public List<ProductResponse> findAvailable(
            @RequestParam(defaultValue = "0") Integer qty) {

        return productService.findAvailableProducts(qty);
    }
}
