package com.example.demo.service;

import com.example.demo.DTOs.CreateUserDTO;
import com.example.demo.DTOs.LoginDTO;
import com.example.demo.DTOs.LoginResDTO;
import com.example.demo.model.UserModel;

public interface UserService {
    public UserModel createUser(CreateUserDTO userDTO);

}
