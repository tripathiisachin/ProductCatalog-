package dev.sachin.productcatalogservice.service;

import dev.sachin.productcatalogservice.model.Product;

public interface IProductService {
    Product getProductById(Long id);
}
