package com.example.notion_like.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.notion_like.entity.Url;


@Repository
public interface UrlRepo extends JpaRepository<Url, Long>{

    Optional<Url> findByShortCode(String shortCode);
}
