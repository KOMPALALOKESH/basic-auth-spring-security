package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/public") // Set base path for all endpoints in this controller
public class HelloController {

    @GetMapping("/hello")
    public ResponseEntity<String> publicHello() {
        System.out.println("HelloController -> Accessed public endpoint: /hello");
        return ResponseEntity.ok("Hello, Public! No authentication required.");
    }
}
