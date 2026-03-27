package com.example.SecurityapplicationWeek4.Services;

import com.example.SecurityapplicationWeek4.Exceptions.ResourceNotFoundexception;
import com.example.SecurityapplicationWeek4.dto.LoginDto;
import com.example.SecurityapplicationWeek4.dto.SignUpDto;
import com.example.SecurityapplicationWeek4.dto.UserDto;
import com.example.SecurityapplicationWeek4.entities.UserEntity;
import com.example.SecurityapplicationWeek4.repositories.UserRepeSitory;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;

import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {

   @Autowired
 private final UserRepeSitory userRepeSitory;

   @Autowired
 private final ModelMapper modelMapper;
   @Autowired
   private final PasswordEncoder passwordEncoder;
    @Override
    public UserDetails loadUserByUsername(String username) {
        return userRepeSitory.findByEmail(username).orElseThrow(()->  new BadCredentialsException("resource not found"));
    }
    public UserEntity getUserByUserId(Long id){
        return userRepeSitory.findById(id).orElseThrow(()-> new BadCredentialsException("user is not found in this id"));
    }
    public UserDto signup(SignUpDto signUpDto) {
        Optional<UserEntity> user = userRepeSitory.findByEmail(signUpDto.getEmail());
    if( user.isPresent()){
        throw new BadCredentialsException("user with email already exists "+signUpDto.getEmail());

    }

 UserEntity toCreate = modelMapper.map(signUpDto,UserEntity.class);
    toCreate.setPassword(passwordEncoder.encode(toCreate.getPassword()));
    UserEntity savedUser = userRepeSitory.save(toCreate);
    return modelMapper.map(savedUser,UserDto.class);

    }


}
