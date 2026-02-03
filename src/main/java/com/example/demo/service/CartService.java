package com.example.demo.service;

import com.example.demo.DTOs.CreateCartDTO;
import com.example.demo.DTOs.UpdateCartDTO;
import com.example.demo.model.CartModel;

import java.util.List;
import java.util.UUID;

public interface CartService {
    public CartModel createCart(CreateCartDTO cartDTO);
    public List<CartModel> getCart();

    public CartModel updateCart(UpdateCartDTO cartDTO);
    public String deleteCartItem(UUID id);

    public String deleteCart();
}
