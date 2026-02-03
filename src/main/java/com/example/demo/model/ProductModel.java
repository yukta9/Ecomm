package com.example.demo.model;


import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.sql.Timestamp;
import java.util.UUID;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter

@Entity
@Table(name = "products")
public class ProductModel {
    @Id
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String name, description, image_url;
    private Double price, original_price, rating;
    private Integer stock_quantity, review_count;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", referencedColumnName = "id")
    private CategoryModel categoryModel;
    @Column(name = "is_featured")
    @JsonProperty("is_featured")
    private boolean is_featured;
    @Column(name = "is_active")
    @JsonProperty("is_active")
    private boolean is_active;
    private Timestamp created_at, updated_at;
}
