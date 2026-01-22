package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {

    @GetMapping("/")
    public String home() {
        return "index"; // Esto cargará templates/index.html
    }

    @GetMapping("/demo")
    public String demo() {
        return "index"; // También puedes acceder desde /demo
    }
}