package com.example.SecurityapplicationWeek4.Services;

import com.example.SecurityapplicationWeek4.entities.UserEntity;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;

import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Set;

@Service
public class JwtService {
      @Value("${jwt.secretKey}")
    private String jwtSecretKey;
      private SecretKey getSecretKey(){
          SecretKey secretKey =Keys.hmacShaKeyFor(jwtSecretKey.getBytes(StandardCharsets.UTF_8));
;
//          System.out.println(secretKey);
          return secretKey;
      }
//    create the jwt token
// verify the jwt token
    public String generateToken(UserEntity user){
     return Jwts.builder().subject(String.valueOf(user.getId())).
                claim("email", user.getEmail())
                .claim("roles", Set.of("ADMIN","USER"))
             .issuedAt(new Date())
             .expiration( new Date( System.currentTimeMillis()+1000*60))
        .signWith( getSecretKey()).compact();

    }

    public Long getUserIdFromToken(String token){
          Claims claims = Jwts.parser().verifyWith( getSecretKey())
                  .build().parseSignedClaims(token).getPayload();
          return Long.valueOf(claims.getSubject());
    }
}
