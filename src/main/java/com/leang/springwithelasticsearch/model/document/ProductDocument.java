package com.leang.springwithelasticsearch.model.document;

import com.leang.springwithelasticsearch.model.entity.Product;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Document(indexName = "products", createIndex = false)
public class ProductDocument {
    @Id
    private Long id;
    // Text is useful for full text search
    @Field(type = FieldType.Text)
    private String name;
    @Field(type = FieldType.Text)
    private String description;
    @Field(type = FieldType.Double)
    private Double price;
    // this is useful for work search or exact match search
    @Field(type = FieldType.Keyword)
    private String category;

    public ProductDocument(Product entity) {
        this.id = entity.getId();
        this.name = entity.getName();
        this.description = entity.getDescription();
        this.price = entity.getPrice();
        this.category = entity.getCategory();
    }
}
