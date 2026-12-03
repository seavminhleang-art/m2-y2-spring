package kh.edu.istad.api_mvc.mvc.repository;

import kh.edu.istad.api_mvc.mvc.domain.Products;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductsRepository extends JpaRepository<Products,Integer> {
}
