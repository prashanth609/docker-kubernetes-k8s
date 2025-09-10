package com.example.a;

import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
@RestController
public class ApplicationA {
    private final RestTemplate restTemplate = new RestTemplate();

    @GetMapping("/call-b")
    public String callB() {
        String response = restTemplate.getForObject("http://microservice-b:8081/hello", String.class);
        return "Response from B: " + response;
    }

    public static void main(String[] args) {
        SpringApplication.run(ApplicationA.class, args);
    }
}
