package dev.sachin.productcatalogservice.controller;

import dev.sachin.productcatalogservice.model.Product;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProductController {
    @PostMapping("/products")
    public Product createProduct(@RequestBody Product product) {
        return product;
    }
}
