package com.example.skill8.controller;

import com.example.skill8.entity.Product;
import com.example.skill8.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductRepository productRepository;

    // Endpoint for category search using derived query
    @GetMapping("/category/{category}")
    public List<Product> getProductsByCategory(@PathVariable String category) {
        return productRepository.findByCategory(category);
    }

    // Endpoint for price range filter using derived query
    @GetMapping("/filter")
    public List<Product> getProductsByPriceRange(
            @RequestParam double min,
            @RequestParam double max) {
        return productRepository.findByPriceBetween(min, max);
    }

    // Endpoint for sorting by price using JPQL
    @GetMapping("/sorted")
    public List<Product> getProductsSortedByPrice() {
        return productRepository.findAllSortedByPrice();
    }

    // Endpoint for products above price using JPQL
    @GetMapping("/expensive/{price}")
    public List<Product> getExpensiveProducts(@PathVariable double price) {
        return productRepository.findByPriceGreaterThan(price);
    }

    // Bonus: JPQL category endpoint
    @GetMapping("/category-jpql/{category}")
    public List<Product> getProductsByCategoryJPQL(@PathVariable String category) {
        return productRepository.findProductsByCategoryJPQL(category);
    }

    // Get all products
    @GetMapping
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
}
