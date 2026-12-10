package kh.edu.istad.api_mvc.mvc.mapper;

import kh.edu.istad.api_mvc.mvc.domain.Category;
import kh.edu.istad.api_mvc.mvc.domain.User;
import kh.edu.istad.api_mvc.mvc.dto.CategoryResponse;
import kh.edu.istad.api_mvc.mvc.dto.UpdateCategoryRequest;
import kh.edu.istad.api_mvc.mvc.dto.UserResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
@Mapper(componentModel = "spring")
public interface CategoryMapper {
    void mapUpdateRequestToCategory(UpdateCategoryRequest updateCategoryRequest, @MappingTarget Category category);
    CategoryResponse fromCategoryResponseToCategory(Category category) ;
}
