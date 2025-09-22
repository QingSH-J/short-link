package com.example.notion_like.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.Index;

@Entity
@Table(name = "urls", indexes ={
    @Index(name = "idx_short_code", columnList="shortCode", unique = true),
    @Index(name = "idx_user_id", columnList="userId"),
    @Index(name = "idx_created_at", columnList="createdAt")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Url {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "short_code",nullable = true, unique = true, length = 8)
    //@NotBlank
    @Size(min = 6, max = 8)
    private String shortCode;

    @Column(name = "original_url", nullable = false, length = 2048)
    @NotBlank
    @Size(max = 2048)
    private String originalUrl;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "expire_time", nullable = true)
    private LocalDateTime expireTime;

    @Column(name = "user_id", nullable = true)
    private Long userId;

}
