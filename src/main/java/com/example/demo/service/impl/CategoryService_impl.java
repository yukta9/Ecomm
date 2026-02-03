package com.example.demo.service.impl;

import com.example.demo.DTOs.CreateCategoryDTO;
import com.example.demo.model.CategoryModel;
import com.example.demo.repository.CategoryRepo;
import com.example.demo.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class CategoryService_impl implements CategoryService {
    @Autowired
    CategoryRepo categoryRepo;
    @Override
    public CategoryModel createCategory(CreateCategoryDTO category) {
        CategoryModel categoryModel = new CategoryModel();
        categoryModel.setName(category.getName());
        categoryModel.setDescription(category.getDescription());
        categoryModel.setImage_url(category.getImage_url());
        categoryModel.setCreated_at(new Timestamp(System.currentTimeMillis()));
        categoryRepo.save(categoryModel);
        return categoryModel;
    }

    @Override
    public String deleteCategory(UUID id) {
        categoryRepo.deleteById(id);
        return "Deleted";
    }

    @Override
    public List<CategoryModel> getCategories() {
        List<CategoryModel> categoryModels = categoryRepo.findAll();
        CategoryModel categoryModel = new CategoryModel(UUID.randomUUID(), "All", "all", "...", new Timestamp(System.currentTimeMillis()));
        categoryModels.add(0,categoryModel);
        return categoryModels;
    }
}
