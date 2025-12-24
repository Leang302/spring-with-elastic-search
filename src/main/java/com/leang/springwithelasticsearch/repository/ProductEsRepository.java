package com.leang.springwithelasticsearch.repository;

import com.leang.springwithelasticsearch.model.document.ProductDocument;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductEsRepository extends ElasticsearchRepository<ProductDocument, Long> {
    Page<ProductDocument> findByNameContainingAndCategory(String trim, String category, Pageable pageable);

    Page<ProductDocument> findByNameContaining(String trim, Pageable pageable);
}
