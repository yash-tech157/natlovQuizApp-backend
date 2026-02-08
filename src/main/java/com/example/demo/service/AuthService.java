package com.example.demo.service;

import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import com.example.demo.dto.UserDTO;

@Service
public class AuthService {
	
	public UserDTO getUserInfo(Authentication authentication) {
		OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();
		
		return new UserDTO();
	}

}
