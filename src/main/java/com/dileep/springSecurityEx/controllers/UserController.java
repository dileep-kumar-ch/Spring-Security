package com.dileep.springSecurityEx.controllers;

import com.dileep.springSecurityEx.model.Users;
import com.dileep.springSecurityEx.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @Autowired
    private UserService userv;

    @PostMapping("/register")
    public Users register(@RequestBody Users user) {
       Users u = userv.register(user);
        return u;
    }

    @PostMapping("/login")
    public String login(@RequestBody Users user) {
       return userv.verify(user);
    }
}
