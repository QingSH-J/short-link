package com.example.notion_like.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.notion_like.entity.UrlAccessLog;

@Repository
public interface UrlAccessLogRepo extends JpaRepository<UrlAccessLog, Long>{
    
}
