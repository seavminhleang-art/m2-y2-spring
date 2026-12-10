package kh.edu.istad.api_mvc.mvc.service;

import kh.edu.istad.api_mvc.mvc.dto.CategoryResponse;
import kh.edu.istad.api_mvc.mvc.dto.UpdateCategoryRequest;
import org.springframework.data.domain.Sort;

import java.util.List;

public interface CategoryService {
    CategoryResponse updatedCategoryById(UpdateCategoryRequest request, Integer id) ;
    List<CategoryResponse> getAllCategory(String name , String sortBY, Sort.Direction direction) ;
}

