package com.example.SecurityapplicationWeek4.repositories;


import com.example.SecurityapplicationWeek4.entities.PostEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PostRepository extends JpaRepository<PostEntity,Long> {

}
