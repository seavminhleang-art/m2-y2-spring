package kh.edu.istad.stockms.repository;

import kh.edu.istad.stockms.mvc.domain.Products;
import kh.edu.istad.stockms.mvc.repository.ProductsRepository;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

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


