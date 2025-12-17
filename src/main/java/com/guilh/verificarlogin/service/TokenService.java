package com.guilh.verificarlogin.service;

import com.guilh.verificarlogin.model.Status;
import com.guilh.verificarlogin.model.TokenModel;
import com.guilh.verificarlogin.model.UserModel;
import com.guilh.verificarlogin.repository.TokenModelRepository;
import com.guilh.verificarlogin.repository.UserModelRepository;
import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class TokenService {
    @Value("${APP_SECRETKEY}")
    private String SECRETKEY;

    @Autowired
    private TokenModelRepository tokenModelRepository;

    @Autowired
    private UserModelRepository userModelRepository;

    @Autowired
    private EmailVerificationService emailVerificationService;

    public void createToken(UserModel user){
        String newToken = Jwts.builder()
                .subject(user.getId().toString())
                .issuedAt(new Date())
                .expiration(new Date(new Date().getTime() + 200000))
                .signWith(getSignKey())
                .compact();

        TokenModel tokenModel = new TokenModel();
        tokenModel.setHashedToken(newToken);
        tokenModel.setUser(user);
        TokenModel token = tokenModelRepository.save(tokenModel);

        if(tokenModelRepository.existsById(user.getId())){
            System.out.println(user.getEmail());
            emailVerificationService.sendEmail(user.getEmail(), token);
        }
    }

    public void verifyToken(String token) {
        Claims claims;
        try {
            claims = Jwts.parser()
                    .verifyWith(getSignKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
        } catch (ExpiredJwtException e) {
            throw new RuntimeException("Link expired!");
        } catch (JwtException e) {
            throw new RuntimeException("Invalid Token!");
        }

        //converter para Long
        TokenModel tokenUser = tokenModelRepository.findById(Long.valueOf(claims.getSubject())).orElseThrow();
        UserModel user = tokenUser.getUser();
        if (user.getIsVerified() == Status.VERIFIED) {
            System.out.println("Email already verified!");
        }
        user.setIsVerified(Status.VERIFIED);
        userModelRepository.save(user);

        tokenModelRepository.deleteById(Long.valueOf(claims.getSubject()));

    }

    private SecretKey getSignKey(){
        byte[] keyBytes = Decoders.BASE64.decode(SECRETKEY);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
