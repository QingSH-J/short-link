package com.example.notion_like.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class CreateUrlResponse {
    
    private String shortCode;
    private String shortUrl;
    private String originalUrl;
    private LocalDateTime createdAt;

    public CreateUrlResponse(String shortCode, String shortUrl, String originalUrl, LocalDateTime createdAt) {
        this.shortCode = shortCode;
        this.shortUrl = shortUrl;
        this.originalUrl = originalUrl;
        this.createdAt = createdAt;
    }
}
