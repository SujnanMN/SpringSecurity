package com.example.SpringSecurity.controller;

import com.example.SpringSecurity.service.SecurityService;
import com.example.SpringSecurity.view.Student;
import com.example.SpringSecurity.view.StudentList;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@RestController
public class SecurityController {

    public SecurityController(SecurityService securityService) {
        this.securityService = securityService;
    }

    SecurityService securityService;


    @RequestMapping("/")
    public String home(HttpServletRequest httpServletRequest) {
        return "THis Is Homepage with session id: " + httpServletRequest.getSession().getId();
    }

    @RequestMapping("/get")
    public List<Student> getAllStudent() {
        return securityService.getStudentList();
    }

    @GetMapping("/csrf")
    public CsrfToken getToken(HttpServletRequest httpServletRequest) {
        return (CsrfToken) httpServletRequest.getAttribute("_csrf");
    }

    @PostMapping("/add")
    public String createStudent(@RequestBody Student student) {
        securityService.updateStudent(student);
        return "Success";
    }
}
