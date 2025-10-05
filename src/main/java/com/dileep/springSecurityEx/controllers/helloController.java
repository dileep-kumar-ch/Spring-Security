package com.dileep.springSecurityEx.controllers;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class helloController {

    @GetMapping("/home")
    public String greet(HttpServletRequest request) {
        return "Hello from spring security " + request.getSession().getId() ; // seesion printing
    }

    // Admin endpoint requiring authentication
    @GetMapping ("/admin")
    public String adminPage() {
        return "This is an admin page, accessible only to authenticated users.";
    }


}
