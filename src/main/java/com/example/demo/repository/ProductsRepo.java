package com.example.demo.repository;

import com.example.demo.model.ProductModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface ProductsRepo extends JpaRepository<ProductModel, UUID> {

    @Query("""
    Select p from ProductModel p where p.categoryModel.name = :type
""")
    List<ProductModel> getProducts(@Param("type") String type);

    @Query("""
Select p from ProductModel p where p.is_featured = true
""")
    List<ProductModel> getProductsbyFeature();
}
