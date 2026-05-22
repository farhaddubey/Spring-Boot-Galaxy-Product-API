package com.knightsnexus.galaxyproductapi.service;

import com.knightsnexus.galaxyproductapi.model.Product;
import com.knightsnexus.galaxyproductapi.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    // Dependency has been created with the reposity class

    public Product save(Product product) {
        return productRepository.save(product);
    }

    public List<Product> getAll() {
        return productRepository.findAll();
    }
}
