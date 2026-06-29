package com.charan.aiecommerceplatform.controller;

import com.charan.aiecommerceplatform.dto.UserDTO;
import com.charan.aiecommerceplatform.entity.User;
import com.charan.aiecommerceplatform.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User registerUser(@Valid @RequestBody UserDTO userDTO) {

        User user = new User();

        user.setName(userDTO.getName());
        user.setEmail(userDTO.getEmail());

        return userService.registerUser(user);
    }

    @GetMapping("/test")
    public String test() {
        return "User API Working";
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }
}