package kh.edu.istad.api_mvc.repository;

import kh.edu.istad.api_mvc.mvc.domain.Products;
import kh.edu.istad.api_mvc.mvc.repository.ProductsRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Optional;
@RequiredArgsConstructor
@SpringBootTest
public class ProductRepositoryTest {




        @Autowired
        private final ProductsRepository productsRepository ;

        @Test
        void testFindAvailableProducts(){
            List<Products> productList = productsRepository.findProductsByIsActive(true,10);


            productList.forEach(product -> {
                IO.println("Products found : " + product.getId() + " - " + product.getName());
            });
        }

    }


