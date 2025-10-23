package com.example.ProductSearch.controller;

import com.example.ProductSearch.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins="http://localhost:3000se")
@RestController
@RequestMapping("/api/products")
@Slf4j
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    @GetMapping("/search")
    public List<String>searchProducts(@RequestParam String name){
        log.info("Received search request for name:{}",name);
        return productService.searchProductNames(name);
    }
}
