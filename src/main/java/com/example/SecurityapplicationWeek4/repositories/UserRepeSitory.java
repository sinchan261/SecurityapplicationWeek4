package com.example.SecurityapplicationWeek4.repositories;

import com.example.SecurityapplicationWeek4.entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepeSitory extends JpaRepository<UserEntity,Long> {

    Optional<UserEntity> findByEmail(String name);
}
