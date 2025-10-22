package com.bank.alibank.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class TestController {

    @GetMapping("/")
    public Map<String, String> home() {
        return Map.of(
            "message", "Welcome to AliBank OAuth2 Authorization Server",
            "version", "1.0.0",
            "endpoints", "Visit /.well-known/oauth-authorization-server for configuration"
        );
    }

    @GetMapping("/user")
    public Map<String, Object> user(Authentication authentication) {
        return Map.of(
            "name", authentication.getName(),
            "authorities", authentication.getAuthorities()
        );
    }
}
