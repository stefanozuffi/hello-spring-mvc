package com.example.demo.controller;

import java.time.LocalDateTime;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;




@Controller
@RequestMapping("/")
public class HomeController {
    @GetMapping("/")
    public String home() {
        return "home";
    }

    @GetMapping("/welcome")
    public String welcome(@RequestParam(name = "name") String name, Model model) {
        model.addAttribute("email", "pippo@inzaghi.com");
        model.addAttribute("currentData", LocalDateTime.now());
        model.addAttribute("name", name);

        return "greetings";
    }
    
    
}
