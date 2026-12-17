package kh.edu.istad.restapi.repository;


import kh.edu.istad.stockMS.model.Product;
import kh.edu.istad.stockMS.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class ProductRepositoryTest {
    @Autowired
     private ProductRepository productRepository;
    @Test
     void testFindAvailableProduct(){
        List<Product> products = productRepository.findAvailableProduct(
                true,
                18

        );
        products.forEach(product -> {
            IO.println("Product found: " + product.getId() + " - " + product.getName());
        });

    }
}
