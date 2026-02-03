package com.example.demo.controller;


import com.example.demo.DTOs.CreateProductDTO;
import com.example.demo.model.ProductModel;
import com.example.demo.service.ProductsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    ProductsService productsService;
    @PostMapping
    public ResponseEntity<?> createProduct(@RequestBody CreateProductDTO productDTO){
        ProductModel productModel = productsService.createProduct(productDTO);
        return ResponseEntity.ok(productModel);
    }

    @GetMapping("/get-all")
    public ResponseEntity<?> getProducts(
            @RequestParam(name = "type", required = false) String typeCategory
    ){
        List<ProductModel> productModels = productsService.getProducts(typeCategory);
        return ResponseEntity.ok(productModels);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getProduct(@PathVariable String id){
        ProductModel productModel = productsService.getProduct(UUID.fromString(id));
        return ResponseEntity.ok(productModel);
    }

    @GetMapping("/features")
    public ResponseEntity<?> getProductsbyFeature(){
        List<ProductModel> productModels = productsService.getProductsbyFeature();
        return ResponseEntity.ok(productModels);
    }
}
