package com.guilh.verificarlogin.controller;

import com.guilh.verificarlogin.dto.UserDTO;
import com.guilh.verificarlogin.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/register")
public class RegisterController {
    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<String> signUp(@RequestBody UserDTO user){
       boolean registerUser = userService.register(user);
       if(registerUser){
           return ResponseEntity.ok("Usuário criado com sucesso!");
       }
       return ResponseEntity.badRequest().build();
    }
}
