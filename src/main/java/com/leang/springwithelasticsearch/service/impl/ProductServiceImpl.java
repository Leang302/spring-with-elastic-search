package com.leang.springwithelasticsearch.service.impl;

import com.leang.springwithelasticsearch.model.document.ProductDocument;
import com.leang.springwithelasticsearch.model.dto.request.ProductRequest;
import com.leang.springwithelasticsearch.model.entity.Product;
import com.leang.springwithelasticsearch.repository.ProductEsRepository;
import com.leang.springwithelasticsearch.repository.ProductRepository;
import com.leang.springwithelasticsearch.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final ProductEsRepository productEsRepository;

    @Override
    public List<?> getAllProducts(Integer page, Integer size, String name, String category) {
        int pageNum = (page != null && page > 0) ? page - 1 : 0;  // Spring is 0-based
        int pageSize = (size != null && size > 0) ? size : 20;
        Pageable pageable = PageRequest.of(pageNum, pageSize, Sort.by("id").ascending());
        boolean hasName = name != null && !name.trim().isEmpty();
        boolean hasCategory = category != null && !category.trim().isEmpty();
        if (!hasName) {
            if (hasCategory) {
                return productEsRepository.findAll(pageable).getContent();
            } else {
                return productRepository.findAll(pageable).getContent();
            }
        } else {
            if (hasCategory) {
                return productEsRepository.findByNameContainingAndCategory(name.trim(), category, pageable).getContent();
            } else {
                return productEsRepository.findByNameContaining(name.trim(), pageable).getContent();
            }
        }
    }

    @Override
    public Product createProduct(ProductRequest productRequest) {
        Product save = productRepository.save(productRequest.toEntity());
        productEsRepository.save(new ProductDocument(save));
        return null;
    }
}
