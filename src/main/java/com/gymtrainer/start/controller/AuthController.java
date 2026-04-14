package com.gymtrainer.start.controller;

import com.gymtrainer.start.model.User;
import com.gymtrainer.start.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService service;

    @PostMapping("/register")
    public  User register(@RequestBody User user)
    {
        return service.register(user);
    }

    @PostMapping("/login")
    public  User login(@RequestBody User user)
    {
        return service.login(user.getEmail(),user.getPassword());
    }

}
