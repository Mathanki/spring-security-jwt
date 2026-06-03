package com.coder.springsecjetdemo.controller;


import com.coder.springsecjetdemo.entity.User;
import com.coder.springsecjetdemo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/demo")
public class SecurityController {

    @Autowired
    private UserService userService;

    @GetMapping("/hello")
    public String greet() {
        return "Hello World ";
    }


}

