package com.cognitia.demo.controller;

import com.cognitia.demo.dto.AuthRequest;
import com.cognitia.demo.services.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class AuthenticationController {


    @Autowired
    CustomUserDetailsService customUserDetailsService;

    @Autowired
    AuthenticationManager authenticationManager;


    @PostMapping("/login")
    public String login(@RequestBody AuthRequest authRequest) {

        try {
            UserDetails userDetails = customUserDetailsService.loadUserByUsername(authRequest.getUsername());

            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            authRequest.getUsername(),
                            authRequest.getPassword()
                    ));
            return "Login successful for user: " + userDetails.getUsername();
        } catch (Exception e) {
            return "Login failed: " + e.getMessage();
        }
    }
}
