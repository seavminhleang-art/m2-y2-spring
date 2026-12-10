package kh.edu.istad.api_mvc.mvc.repository;

import kh.edu.istad.api_mvc.mvc.domain.Products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductsRepository extends JpaRepository<Products,Integer> {


    @Query("""
       SELECT p  , p.isActive , p.qty
       from Products as p
       where p.isActive =:isActive and p.qty > : qty
       
""")
    List<Products> findProductsByIsActive(Boolean isActive, Integer qty);
}
