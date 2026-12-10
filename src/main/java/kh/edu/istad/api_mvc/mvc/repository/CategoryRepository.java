package kh.edu.istad.api_mvc.mvc.repository;

import jakarta.transaction.Transactional;
import kh.edu.istad.api_mvc.mvc.domain.Category;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import javax.naming.ldap.SortKey;
import java.util.List;

public interface CategoryRepository extends JpaRepository<Category,Integer> {
    @Transactional
    @Modifying
    @Query("UPDATE Category c SET c.icon = :icon WHERE c.id = :id")
    void updateCategoryIcon(Integer id,
                             String icon);

    @Query ( "select  c from  Category c where lower(c.name) like %?#{[0].toLowerCase()}%")
    List<Category>filterCategories (String name , Sort sort);
}
