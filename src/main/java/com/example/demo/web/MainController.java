package com.example.demo.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    @GetMapping("/login")
    public String login() {
        return "login"; // This returns login.html
    }

    @GetMapping("/")
    public String home() {
        return "index"; // This returns index.html (the landing page)
    }
}