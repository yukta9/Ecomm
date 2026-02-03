package com.example.demo.controller;


import com.example.demo.DTOs.CreateCategoryDTO;
import com.example.demo.model.CategoryModel;
import com.example.demo.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/category")
public class CategoryController {
    @Autowired
    CategoryService categoryService;
    @PostMapping
    public ResponseEntity<?> createCategory(@RequestBody  CreateCategoryDTO category){
        CategoryModel categoryModel = categoryService.createCategory(category);
        return ResponseEntity.ok(categoryModel);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCategory(@PathVariable String id){
        String msg = categoryService.deleteCategory(UUID.fromString(id));
        return ResponseEntity.ok(msg);
    }

    @GetMapping("/get-all")
    public ResponseEntity<?> getCategories(){
        List<CategoryModel> categoryModels = categoryService.getCategories();
        return ResponseEntity.ok(categoryModels);
    }
}
