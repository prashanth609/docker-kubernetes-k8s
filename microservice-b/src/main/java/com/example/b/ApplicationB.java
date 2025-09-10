package com.example.b;

import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.*;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication
@RestController
public class ApplicationB {

    @GetMapping("/hello")
    public String hello() {
        return "Hello from Stateful Service B!";
    }

    public static void main(String[] args) {
        SpringApplication.run(ApplicationB.class, args);
    }
}
