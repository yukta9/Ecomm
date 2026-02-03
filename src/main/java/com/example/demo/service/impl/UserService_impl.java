package com.example.demo.service.impl;

import com.example.demo.DTOs.CreateUserDTO;
import com.example.demo.DTOs.LoginDTO;
import com.example.demo.DTOs.LoginResDTO;
import com.example.demo.model.UserModel;
import com.example.demo.repository.UserRepo;
import com.example.demo.secuity.JWTUtils;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;

@Service
public class UserService_impl implements UserService {
    @Autowired
    UserRepo userRepo;

    @Override
    public UserModel createUser(CreateUserDTO userDTO) {
        UserModel userModel = new UserModel();
        userModel.setEmail(userDTO.getEmail());
        userModel.setName(userDTO.getName());
        // userModel.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        userModel.setCreated_at(new Timestamp(System.currentTimeMillis()));
        userModel.setUpdated_at(new Timestamp(System.currentTimeMillis()));
        userRepo.save(userModel);
        return userModel;
    }

}
