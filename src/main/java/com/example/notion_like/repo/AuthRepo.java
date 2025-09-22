package com.example.notion_like.repo;

import org.springframework.stereotype.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.notion_like.entity.User;
@Repository
public interface AuthRepo extends JpaRepository<User, Long> {


    //access user by username
    Optional<User> findByUsername(String username);

    //check if email exists
    boolean existsByEmail(String email);

    boolean existsByUsername(String username);
    
}
