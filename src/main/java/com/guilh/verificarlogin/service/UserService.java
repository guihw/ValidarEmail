package com.guilh.verificarlogin.service;

import com.guilh.verificarlogin.dto.UserDTO;
import com.guilh.verificarlogin.model.Status;
import com.guilh.verificarlogin.model.UserModel;
import com.guilh.verificarlogin.repository.UserModelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserModelRepository userModelRepository;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public boolean register(UserDTO userDTO){
        String hashedPassword = passwordEncoder.encode(userDTO.password());
        if (!userModelRepository.existsByEmail(userDTO.email())){
            UserModel user = new UserModel();
            user.setName(userDTO.name());
            user.setEmail(userDTO.email());
            user.setPassword(hashedPassword);
            user.setIsVerified(Status.UNVERIFIED);
            userModelRepository.save(user);

            if (userModelRepository.existsByEmail(userDTO.email())){
                tokenService.createToken(user);
                return true;
            }
        }
        return false;
    }
}
