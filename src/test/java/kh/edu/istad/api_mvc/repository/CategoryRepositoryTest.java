package kh.edu.istad.api_mvc.repository;

import kh.edu.istad.api_mvc.mvc.domain.Category;
import kh.edu.istad.api_mvc.mvc.domain.Products;
import kh.edu.istad.api_mvc.mvc.repository.CategoryRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Sort;

import java.util.List;

@SpringBootTest
public class CategoryRepositoryTest {
    @Autowired
    private CategoryRepository categoryRepository;

    @Test
    void testUpdateCategoryIcon() {
        Integer id = 1;
        String icon = "electronics.png";
        categoryRepository.updateCategoryIcon(id, icon);
    }
     @Test
    void testFilterCategories () {
         String name = "nic" ;
         Sort sort = Sort.by(Sort.Direction.ASC,"name");
        List <Category> categories = categoryRepository.filterCategories(name,sort) ;
          categories.forEach(category -> {
             IO.println("Category found : " +  category.getName());

         });
    }



}
