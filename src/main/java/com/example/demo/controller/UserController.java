package com.example.demo.controller;
import com.example.demo.dto.LoginDTO;
import com.example.demo.model.UserAccount;
import com.example.demo.serviceimpl.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/blog/user")
public class UserController {
    @Autowired
    UserServiceImpl userService;
    @PostMapping("/add")
    public String addUser(@RequestBody UserAccount user){
        return userService.registerUser(user);
    }
    @GetMapping("/login")
    public String getUser(@RequestBody LoginDTO login){
        userService.loginUser(login);
        return "Login Successfully";
    }
}
