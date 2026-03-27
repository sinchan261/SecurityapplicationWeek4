package com.example.SecurityapplicationWeek4.config;

import com.example.SecurityapplicationWeek4.filters.JwtAuthFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class WebSecurityConfig {
    @Autowired
 private final JwtAuthFilter jwtAuthFilter;
    @Bean
    SecurityFilterChain securityFliterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity
                .csrf(csrf -> csrf.disable())   // 🔥 REQUIRED for POST
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/error", "/public/**", "/auth/**").permitAll()
                        .requestMatchers("/posts/**").authenticated()
                        .anyRequest().authenticated()

                )  .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

//                .formLogin(Customizer.withDefaults());

        return httpSecurity.build();
    }

}




//    SecurityFilterChain  securityFliterChain(HttpSecurity httpSecurity)throws Exception{
//        httpSecurity.authorizeHttpRequests(auth->auth
//                .requestMatchers("/posts/**").hasAnyRole("ADMIN")
//                        .requestMatchers("/error","/public/**,/auth/**").permitAll()
//                        .anyRequest().authenticated())
//                .formLogin(Customizer.withDefaults());
//         return httpSecurity.build();
////        remember about cors security
////        authorizationHttpRequest().anyRequest().authenticated()
////        .requestMatchers("/posts").permit all() it allow to peroform getRequest of all user with /posts but not /posts/1
////        requestMatchere("/posts/**").hashAnyRole("ADMIN")
////        anyRequest().authenticated()
////csrf(csrfConfig ->csrfConfig.diable())
////you can diable csrfConfig in frontend form
////.sessionManagement(sessionConfig->sessionConfig.sessionCreatePolicy(SessionCreationPolicy.STATELESS))
//// you tells that you do not want any session in frontend
//    }

//    @Bean
//    public UserDetailsService userDetailsService(){
//        UserDetails user = User.withUsername("saikat")
//                .password(passwordEncoder().encode("1234")).roles("ADMIN").build();
//
//
//        UserDetails user2 = User.withUsername("mainak")
//                .password(passwordEncoder().encode("1235")).roles("STUDENT").build();
//        return new InMemoryUserDetailsManager(user,user2);
//    }