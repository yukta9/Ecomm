package com.example.demo.service;

import com.example.demo.DTOs.CreateCategoryDTO;
import com.example.demo.model.CategoryModel;

import java.util.List;
import java.util.UUID;

public interface CategoryService {
    public CategoryModel createCategory(CreateCategoryDTO category);
    public String deleteCategory(UUID id);
    public List<CategoryModel> getCategories();
}
