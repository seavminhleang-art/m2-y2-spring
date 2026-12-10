package kh.edu.istad.api_mvc.mvc.web.controller;

import kh.edu.istad.api_mvc.mvc.dto.CategoryResponse;
import kh.edu.istad.api_mvc.mvc.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/vi/categories")
public class CategoryController {
    private final CategoryService categoryService;
    @GetMapping
    public List<CategoryResponse> getAllCategory(
            @RequestParam(defaultValue = "") String name,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "ASC") Sort.Direction direction) {

        return categoryService.getAllCategory(name, sortBy, direction);
    }
}
