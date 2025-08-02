package com.example.SpringSecurity.controller;

import com.example.SpringSecurity.service.UserService;
import com.example.SpringSecurity.view.Users;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public String register(@RequestBody Users user) {
        userService.saveUser(user);
        return "Success";
    }

    @PostMapping("/login")
    public String signIn(@RequestBody Users user) {
        return userService.verify(user);
    }

}
