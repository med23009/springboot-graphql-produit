package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class GraphiQLController {
    
    @GetMapping({"/", "/graphiql"})
    public String index() {
        return "redirect:/graphiql.html";
    }
}