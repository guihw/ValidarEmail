package com.guilh.verificarlogin.controller;

import com.guilh.verificarlogin.service.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class TokenVerificationController {
    @Autowired
    private TokenService tokenService;

    @GetMapping("/verify")
    public void verifyEmail(@RequestParam String token){
        tokenService.verifyToken(token);
    }
}
