package com.example.skill8.config;

import com.example.skill8.entity.Product;
import com.example.skill8.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final ProductRepository productRepository;

    public DataInitializer(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Sample products for Electronics category
        productRepository.save(new Product("Laptop Dell XPS", "Electronics", 1200.0));
        productRepository.save(new Product("iPhone 15 Pro", "Electronics", 1100.0));
        productRepository.save(new Product("Samsung TV 55\"", "Electronics", 600.0));
        productRepository.save(new Product("AirPods Pro", "Electronics", 250.0));

        // Sample products for Clothing category
        productRepository.save(new Product("Levis Jeans", "Clothing", 80.0));
        productRepository.save(new Product("Nike Air Max", "Clothing", 150.0));
        productRepository.save(new Product("Adidas Hoodie", "Clothing", 60.0));

        // Sample products for Books category
        productRepository.save(new Product("Spring Boot in Action", "Books", 45.0));
        productRepository.save(new Product("Clean Code", "Books", 35.0));
        productRepository.save(new Product("Java The Complete Reference", "Books", 55.0));

        System.out.println("Sample data inserted successfully!");
    }
}
