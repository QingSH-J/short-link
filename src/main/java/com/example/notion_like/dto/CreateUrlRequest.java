package com.example.notion_like.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateUrlRequest {
    @NotBlank
    private String originalUrl;
}
