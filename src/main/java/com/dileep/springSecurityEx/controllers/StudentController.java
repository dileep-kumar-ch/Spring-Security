package com.dileep.springSecurityEx.controllers;

import com.dileep.springSecurityEx.model.student;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {

    private ArrayList<student> studentlist = new ArrayList<>(List.of(
            new student(1, "dileep",60),
            new student(2, "salaar",99)
            ));


    @GetMapping("/students")
    List<student> allStudents() {
        return studentlist;
    }

    @GetMapping("/csrfToken")
    public CsrfToken token(HttpServletRequest request) {
        return (CsrfToken) request.getAttribute("_csrf");
    }

    @PostMapping("/students")   // cant do with csrf is not there
    public student addStudent(@RequestBody student s) {
        studentlist.add(s);
        return s;
    }

}
