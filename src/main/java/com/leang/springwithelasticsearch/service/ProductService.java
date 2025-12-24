package com.leang.springwithelasticsearch.service;

import com.leang.springwithelasticsearch.model.dto.request.ProductRequest;
import com.leang.springwithelasticsearch.model.entity.Product;

import java.util.List;

public interface ProductService {
    List<?> getAllProducts(Integer page, Integer size, String name, String category);

    Product createProduct(ProductRequest productRequest);
}
