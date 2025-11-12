package com.example.SpringSecurityExample.controller;

import com.example.SpringSecurityExample.model.Users;
import com.example.SpringSecurityExample.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public Users addUser(@RequestBody Users user)
    {
        return userService.addUser(user);
    }
}
