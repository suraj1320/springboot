package com.example.Inheritance.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Conntrollerpage {
    
    @GetMapping ("/")
    public String index(){
        return "index";
    }
}
