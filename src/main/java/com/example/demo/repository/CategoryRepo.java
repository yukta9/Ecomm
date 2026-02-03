package com.example.demo.repository;

import com.example.demo.model.CategoryModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CategoryRepo extends JpaRepository<CategoryModel, UUID> {
}
