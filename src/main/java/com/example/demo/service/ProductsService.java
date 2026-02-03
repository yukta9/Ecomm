package com.example.demo.service;

import com.example.demo.DTOs.CreateProductDTO;
import com.example.demo.model.ProductModel;

import java.util.List;
import java.util.UUID;

public interface ProductsService {
    public ProductModel createProduct(CreateProductDTO productDTO);

    public List<ProductModel> getProducts(String type);
    public ProductModel getProduct(UUID id);

    public List<ProductModel> getProductsbyFeature();
}
