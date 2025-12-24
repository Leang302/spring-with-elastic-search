package com.leang.springwithelasticsearch.controller;

import com.leang.springwithelasticsearch.model.dto.request.ProductRequest;
import com.leang.springwithelasticsearch.model.entity.Product;
import com.leang.springwithelasticsearch.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping
    public List<?> getAllProducts(@RequestParam(defaultValue = "1") Integer page, @RequestParam(defaultValue = "10") Integer size, @RequestParam(required = false) String name, @RequestParam(required = false) String category) {
        return productService.getAllProducts(page, size, name, category);
    }
    @PostMapping
    public Product createProduct(@RequestBody ProductRequest productRequest){
        return productService.createProduct(productRequest);
    }
}
