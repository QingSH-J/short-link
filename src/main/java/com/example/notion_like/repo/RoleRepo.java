package com.example.notion_like.repo;

import org.springframework.stereotype.Repository;

import com.example.notion_like.entity.Role;

import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface RoleRepo extends JpaRepository<Role, Long> {

    Role findByName(String name);
    
}
