package kh.edu.istad.stockMS.controller;

import kh.edu.istad.stockMS.model.Product;
import kh.edu.istad.stockMS.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductRepository productRepository;

    // Create product
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public Product create(@RequestBody Product product) {
        product.setId(null);
        return productRepository.save(product);
    }

    // Get all products
    @GetMapping
    public List<Product> getAll() {
        return productRepository.findAll();
    }

    // Get product by ID
    @GetMapping("/{id}")
    public Product getById(@PathVariable Integer id) {
        return productRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Product not found"));
    }

    // Find available products
    @GetMapping("/available")
    public List<Product> getAvailableProduct(
            @RequestParam Boolean isAvailable,
            @RequestParam Integer quantity
    ) {
        return productRepository.findAvailableProduct(
                isAvailable,
                quantity
        );
    }
}