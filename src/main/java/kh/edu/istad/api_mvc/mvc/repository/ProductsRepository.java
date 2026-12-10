package kh.edu.istad.api_mvc.mvc.repository;

import kh.edu.istad.api_mvc.mvc.domain.Products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductsRepository extends JpaRepository<Products,Integer> {


    @Query("""
       SELECT p  , p.isAvailable , p.qty
       from Products as p
       where p.isAvailable =:isAvailable and p.qty > : qty
       
""")
    List<Products> findProductsByIsActive(Boolean isAvailable, Integer qty);
}
