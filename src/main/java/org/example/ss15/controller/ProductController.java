package org.example.ss15.controller;

import lombok.RequiredArgsConstructor;
import org.example.ss15.entity.Product;
import org.example.ss15.service.ProductService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    // tất cả user đều xem được
    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    // ADMIN / STAFF
    @PreAuthorize("hasAnyRole('ADMIN','STAFF')")
    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        return productService.createProduct(product);
    }

    // ADMIN / STAFF
    @PreAuthorize("hasAnyRole('ADMIN','STAFF')")
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id,
                                 @RequestBody Product product) {
        return productService.updateProduct(id, product);
    }

    // ADMIN / STAFF
    @PreAuthorize("hasAnyRole('ADMIN','STAFF')")
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }

}
