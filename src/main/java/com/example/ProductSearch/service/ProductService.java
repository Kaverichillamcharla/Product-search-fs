package com.example.ProductSearch.service;

import com.example.ProductSearch.model.Product;
import com.example.ProductSearch.repository.ProductRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    public List<String> searchProductNames(String name){
        log.info("Searching for products with query:{}",name);
        if(name== null|| name.length()<3){
            log.warn("Name too short:{}",name);
            return List.of();
        }
        name = name.trim();
        List<Product> products = productRepository.findByProductNameContainingIgnoreCase(name);
        List<String> productNames = products.stream()
                .map(Product::getProductName)
                .toList();

        log.info("Found {} results for name '{}'", productNames.size(), name);
        return productNames;


    }
}
