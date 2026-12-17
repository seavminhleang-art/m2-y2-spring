package kh.edu.istad.stockms.mvc.service.impl;

import jakarta.transaction.Transactional;
import kh.edu.istad.stockms.mvc.domain.Category;
import kh.edu.istad.stockms.mvc.dto.CategoryResponse;
import kh.edu.istad.stockms.mvc.dto.UpdateCategoryRequest;
import kh.edu.istad.stockms.mvc.mapper.CategoryMapper;
import kh.edu.istad.stockms.mvc.repository.CategoryRepository;
import kh.edu.istad.stockms.mvc.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
@RequiredArgsConstructor
@Service
public class CategoryServiceImpl implements CategoryService {
 private final CategoryRepository categoryRepository;
 private final CategoryMapper mapper;
    @Override
    @Transactional
    public CategoryResponse updatedCategoryById(UpdateCategoryRequest request, Integer id) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Category not found"));

        mapper.mapUpdateRequestToCategory(request, category);

        return mapper.fromCategoryResponseToCategory(categoryRepository.save(category));
    }

    @Override
    public List<CategoryResponse> getAllCategory(String name, String sortBy, Sort.Direction direction) {

        if (!List.of("id", "name").contains(sortBy)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid sort field");
        }

        return categoryRepository.filterCategories(name, Sort.by(direction, sortBy))
                .stream()
                .map(mapper::fromCategoryResponseToCategory)
                .toList();
    }
}
