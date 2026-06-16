package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HellowController {

    @GetMapping("/hellow")
    public String hellow() {
        return "<h1>Hello jjojfas, Worlhhjhd! jo how are you i am fine </h1>";
    }
}
