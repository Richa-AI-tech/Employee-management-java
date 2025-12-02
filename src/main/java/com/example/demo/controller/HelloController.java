package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.constraints.Size;

@RestController
@RequestMapping("/api")
@Validated
public class HelloController {

    @GetMapping("/hello")
    public ResponseEntity<String> hello(
            @RequestParam(defaultValue = "world") @Size(max = 50) String name) {
        return ResponseEntity.ok("Hello, " + name + "!");
    }
}
