package com.example.springsecurityproject.Repository;

import com.example.springsecurityproject.Entity.Session;
import com.example.springsecurityproject.Entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SessionInterface extends JpaRepository<Session,Long> {
    List<Session> findByUser(UserEntity user);

    Optional<Session> findByRefreshToken(String refreshToken);
}
