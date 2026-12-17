package kh.edu.istad.stockms.mvc.web.controller;

import kh.edu.istad.stockms.mvc.dto.CategoryResponse;
import kh.edu.istad.stockms.mvc.dto.UpdateCategoryRequest;
import kh.edu.istad.stockms.mvc.repository.CategoryRepository;
import kh.edu.istad.stockms.mvc.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/vi/categories")
public class CategoryController {
    private final CategoryService categoryService;
    private final CategoryRepository categoryRepository;
    @GetMapping
    public List<CategoryResponse> getAllCategory(
            @RequestParam(defaultValue = "") String name,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "ASC") Sort.Direction direction) {

        return categoryService.getAllCategory(name, sortBy, direction);
    }
    @PatchMapping("/{id}/icon")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void updateIcon(@PathVariable Integer id,
                           @RequestBody UpdateCategoryRequest request) {
        if (!categoryRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found");
        }
        categoryRepository.updateCategoryIcon(id, request.icon());
    }
}
