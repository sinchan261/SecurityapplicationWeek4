package com.example.SecurityapplicationWeek4.controllers;

import com.example.SecurityapplicationWeek4.Services.Authservice;
import com.example.SecurityapplicationWeek4.Services.UserService;
import com.example.SecurityapplicationWeek4.dto.LoginDto;
import com.example.SecurityapplicationWeek4.dto.SignUpDto;
import com.example.SecurityapplicationWeek4.dto.UserDto;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.http.HttpResponse;

@RestController
@RequestMapping( path = "/auth")
@RequiredArgsConstructor
public class AuthController {

    @Autowired
    private final UserService userService;
    @Autowired final Authservice authservice;
    @GetMapping("/")
    ResponseEntity<String> hello(){
        return new ResponseEntity<>("hello welcome to our website",HttpStatus.OK);
    }
     @PostMapping("/signup")
    ResponseEntity<UserDto> signup(@RequestBody SignUpDto signUpDto){
       UserDto userDto = userService.signup(signUpDto);
       return new ResponseEntity<>(userDto, HttpStatus.OK);
     }
      @PostMapping("/login")
     ResponseEntity<String> login(@RequestBody LoginDto loginDto, HttpServletResponse httpServletResponse){
        String token = authservice.login(loginDto);
        Cookie cookie = new Cookie("token",token);
        cookie.setHttpOnly(true);
        httpServletResponse.addCookie(cookie);
        return new ResponseEntity<>(token,HttpStatus.OK);
     }
}
