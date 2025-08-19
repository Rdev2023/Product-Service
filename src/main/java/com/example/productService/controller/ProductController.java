package com.example.productService.controller;

import com.example.productService.model.Product;
import com.example.productService.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return service.getAll();
    }

    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        return service.save(product);
    }

    @GetMapping("/{id}")
    public Product getProductId(@PathVariable Long id) {
        return service.getAll()
                      .stream()
                      .filter(product -> product.getId().equals(id))
                      .toList().get(0);
    }
}

