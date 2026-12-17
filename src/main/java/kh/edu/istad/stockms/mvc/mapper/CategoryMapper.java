package kh.edu.istad.stockms.mvc.mapper;

import kh.edu.istad.stockms.mvc.domain.Category;
import kh.edu.istad.stockms.mvc.dto.CategoryResponse;
import kh.edu.istad.stockms.mvc.dto.UpdateCategoryRequest;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
@Mapper(componentModel = "spring")
public interface CategoryMapper {
    void mapUpdateRequestToCategory(UpdateCategoryRequest updateCategoryRequest, @MappingTarget Category category);
    CategoryResponse fromCategoryResponseToCategory(Category category) ;
}
