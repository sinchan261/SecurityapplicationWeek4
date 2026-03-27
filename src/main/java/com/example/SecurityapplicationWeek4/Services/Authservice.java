package com.example.SecurityapplicationWeek4.Services;

import com.example.SecurityapplicationWeek4.dto.LoginDto;
import com.example.SecurityapplicationWeek4.entities.UserEntity;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class Authservice {
    @Autowired
    private final AuthenticationManager authenticationManager;
    @Autowired
    private final JwtService jwtService;

    public String login(LoginDto loginDto) {
        Authentication authenticationManager1 = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginDto.getEmail(),loginDto.getPassword())
        );

        UserEntity user =(UserEntity) authenticationManager1.getPrincipal();
    System.out.println(user);
        return jwtService.generateToken(user);
    }
}
