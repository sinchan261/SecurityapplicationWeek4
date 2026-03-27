package com.example.SecurityapplicationWeek4.auth;

import org.springframework.data.domain.AuditorAware;

import java.util.Optional;

public class AuditorAwareImple implements AuditorAware<String> {
    @Override
    public Optional<String> getCurrentAuditor() {
//        get security context
        //get authentication
        //gete the principle
        //get the username
        return Optional.of("saikat sinchan ghosh");
    }
}
