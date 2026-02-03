package com.example.demo.service.impl;

import com.example.demo.DTOs.CreateCartDTO;
import com.example.demo.DTOs.UpdateCartDTO;
import com.example.demo.model.CartModel;
import com.example.demo.model.ProductModel;
import com.example.demo.model.UserModel;
import com.example.demo.repository.CartRepo;
import com.example.demo.repository.ProductsRepo;
import com.example.demo.repository.UserRepo;
import com.example.demo.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.List;
import java.util.UUID;


@Service
public class CartService_impl implements CartService {

    @Autowired
    CartRepo cartRepo;
    @Autowired
    UserRepo userRepo;
    @Autowired
    ProductsRepo productsRepo;
    @Override
    public CartModel createCart(CreateCartDTO cartDTO) {
        CartModel cartModel = new CartModel();
        cartModel.setQuantity(cartDTO.getQuantity());
        cartModel.setCreated_at(new Timestamp(System.currentTimeMillis()));
        cartModel.setUpdated_at(new Timestamp(System.currentTimeMillis()));
        ProductModel productModel = productsRepo.findById(UUID.fromString(cartDTO.getProduct_id())).orElseThrow(() -> new RuntimeException());
        cartModel.setProductModel(productModel);
        UserModel userModel = userRepo.findById(UUID.fromString(cartDTO.getUser_id())).orElseThrow(() -> new RuntimeException());
        cartModel.setUser(userModel);
        cartRepo.save(cartModel);
        return cartModel;
    }

    @Override
    public List<CartModel> getCart() {
        List<CartModel> cartModelList = cartRepo.findAll();
        return cartModelList;
    }

    @Override
    public CartModel updateCart(UpdateCartDTO cartDTO) {
        CartModel cartModel = cartRepo.findById(UUID.fromString(cartDTO.getId())).orElseThrow(() -> new RuntimeException());
        cartModel.setQuantity(cartDTO.getQuantity());
        cartRepo.save(cartModel);
        return cartModel;
    }

    @Override
    public String deleteCartItem(UUID id) {
        cartRepo.deleteById(id);
        return "Deleted cart item";
    }

    @Override
    public String deleteCart() {
        cartRepo.deleteAll();
        return "All items deleted";
    }
}
