package com.example.demo.service;
import com.example.demo.dto.LoginDTO;
import com.example.demo.model.UserAccount;

public interface UserService {
    String registerUser(UserAccount user);
    String loginUser(LoginDTO login);
}