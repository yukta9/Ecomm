package com.example.demo.DTOs;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter

public class CreateProductDTO {
    private String name, description, image_url, category_id;
    private Double price, original_price, rating;
    private Integer stock_quantity, review_count;
    private boolean is_featured, is_active;
}
