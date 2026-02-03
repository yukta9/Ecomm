package com.example.demo.controller;


import com.example.demo.DTOs.CreateCartDTO;
import com.example.demo.DTOs.UpdateCartDTO;
import com.example.demo.model.CartModel;
import com.example.demo.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    CartService cartService;
    @PostMapping
    public ResponseEntity<?> createCart(@RequestBody CreateCartDTO cartDTO){
        CartModel cartModel = cartService.createCart(cartDTO);
        return ResponseEntity.ok(cartModel);
    }

    @GetMapping
    public ResponseEntity<?> getCart(){
        List<CartModel> cartModelList = cartService.getCart();
        return ResponseEntity.ok(cartModelList);
    }

    @PutMapping
    public ResponseEntity<?> updateCart(@RequestBody UpdateCartDTO cartDTO){
        CartModel cartModel = cartService.updateCart(cartDTO);
        return ResponseEntity.ok(cartModel);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCartItem(@PathVariable String id){
        String msg = cartService.deleteCartItem(UUID.fromString(id));
        return ResponseEntity.ok(msg);
    }

    @DeleteMapping
    public ResponseEntity<?> deleteCart(){
        String msg = cartService.deleteCart();
        return ResponseEntity.ok(msg);
    }
}
