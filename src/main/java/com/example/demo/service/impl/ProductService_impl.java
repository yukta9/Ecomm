package com.example.demo.service.impl;

import com.example.demo.DTOs.CreateProductDTO;
import com.example.demo.model.CategoryModel;
import com.example.demo.model.ProductModel;
import com.example.demo.repository.CategoryRepo;
import com.example.demo.repository.ProductsRepo;
import com.example.demo.service.ProductsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.List;
import java.util.UUID;

@Service
public class ProductService_impl implements ProductsService {
    @Autowired
    ProductsRepo productsRepo;

    @Autowired
    CategoryRepo categoryRepo;
    @Override
    public ProductModel createProduct(CreateProductDTO productDTO) {
        ProductModel productModel = new ProductModel();
        productModel.setName(productDTO.getName());
        productModel.setDescription(productDTO.getDescription());
        productModel.setImage_url(productDTO.getImage_url());
        productModel.setPrice(productDTO.getPrice());
        productModel.setOriginal_price(productDTO.getOriginal_price());
        productModel.setRating(productDTO.getRating());
        productModel.setStock_quantity(productDTO.getStock_quantity());
        productModel.setReview_count(productDTO.getReview_count());
        productModel.set_featured(productModel.is_featured());
        productModel.set_active(productDTO.is_active());
        productModel.setCreated_at(new Timestamp(System.currentTimeMillis()));
        productModel.setUpdated_at(new Timestamp(System.currentTimeMillis()));
        CategoryModel categoryModel = categoryRepo.findById(UUID.fromString(productDTO.getCategory_id())).orElseThrow(() -> new RuntimeException());
        productModel.setCategoryModel(categoryModel);
        productsRepo.save(productModel);
        return productModel;
    }

    @Override
    public List<ProductModel> getProducts(String type) {
        if(type.matches("All")){
            List<ProductModel> productModels = productsRepo.findAll();
            return productModels;
        }
        List<ProductModel> productModels = productsRepo.getProducts(type);
        return productModels;
    }

    @Override
    public ProductModel getProduct(UUID id) {
        ProductModel productModel = productsRepo.findById(id).orElseThrow(() -> new RuntimeException());
        return productModel;
    }

    @Override
    public List<ProductModel> getProductsbyFeature() {
        List<ProductModel> productModels = productsRepo.getProductsbyFeature();
        return productModels;
    }
}
