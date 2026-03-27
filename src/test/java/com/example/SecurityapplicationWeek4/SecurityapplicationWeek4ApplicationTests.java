package com.example.SecurityapplicationWeek4;

import com.example.SecurityapplicationWeek4.Services.JwtService;
import com.example.SecurityapplicationWeek4.entities.UserEntity;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SecurityapplicationWeek4ApplicationTests {
   @Autowired
   private JwtService jwtService;
	@Test
	void contextLoads() {
//        UserEntity userEntity = new UserEntity(1L,"saikat","saikat@gmail.com","1234");
//        String token = jwtService.generateToken(userEntity);
//        System.out.println(token);
////        Long id = jwtService.getUserIdFromToken(token);
////        System.out.println(id);
	}


}
