package com.example.demo.repository;

import com.example.demo.model.CartModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CartRepo extends JpaRepository<CartModel, UUID> {
}
