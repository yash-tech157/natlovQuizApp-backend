package com.example.demo.service;

import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;
import java.util.Collections;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.oauth2.core.user.OAuth2User;

import com.example.demo.entity.Role;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;

import lombok.RequiredArgsConstructor;

import java.util.*;
@Service
@RequiredArgsConstructor
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

    private final UserRepository userRepository;

   @Override
public OAuth2User loadUser(OAuth2UserRequest userRequest) {
    OAuth2User oAuth2User = super.loadUser(userRequest);
    String email = oAuth2User.getAttribute("email");
    String name = oAuth2User.getAttribute("name");

    // Fix: Save the user if they are not found instead of throwing an error
//    User user = userRepository.findByEmail(email)
//            .orElseGet(() -> {
//                User newUser = new User();
//                newUser.setEmail(email);
//                newUser.setName(name);
//                newUser.setRole(Role.ROLE_PLAYER); // Default role for new users
//                newUser.setProvider("OAUTH2");
//                return userRepository.save(newUser);
//            });
    User user = userRepository.findByEmail(email)
            .orElseGet(() -> {
                User newUser = new User();
                newUser.setEmail(email);
                newUser.setName(name);
                newUser.setProvider("OAUTH2");
                
                // Logic to assign GameMaster role to specific emails
                if ("yashrajathakur@gmail.com".equals(email)) {
                    newUser.setRole(Role.ROLE_GAMEMASTER);
                } else {
                    newUser.setRole(Role.ROLE_PLAYER);
                }
                return userRepository.save(newUser);
            });
    return new DefaultOAuth2User(
            Collections.singleton(new SimpleGrantedAuthority(user.getRole().name())),
            oAuth2User.getAttributes(),
            "name"
    );
}
}