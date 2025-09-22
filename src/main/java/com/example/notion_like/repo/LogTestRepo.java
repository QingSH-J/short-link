package com.example.notion_like.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.notion_like.entity.LogTest;

public interface LogTestRepo extends JpaRepository<LogTest, Long>{
    
}
