package com.example.demo.controller;


import com.example.demo.DTOs.CreateUserDTO;
import com.example.demo.model.UserModel;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    UserService userService;
    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody CreateUserDTO userDTO){
        UserModel userModel = userService.createUser(userDTO);
        return ResponseEntity.ok(userModel);
    }

}
