package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;

public class AuthController {

	// main/java/com/example/demo/controller/AuthController.java

	@GetMapping("/me")
	public ResponseEntity<?> getMe(Authentication authentication) {
	    if (authentication == null || !authentication.isAuthenticated()) {
	        return ResponseEntity.status(401).build();
	    }
	    return ResponseEntity.ok(authentication.getPrincipal());
	}
}
