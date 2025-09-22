package com.example.notion_like.entity;

import jakarta.persistence.Table;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import lombok.Data;

@Entity
@Data
@Table(name = "url_access_logs", indexes = {
    @Index(name = "idx_url_access_log_timestamp", columnList = "timestamp"),
    @Index(name = "idx_short_code", columnList = "short_code")
})
public class UrlAccessLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "url_id", nullable = false)
    private Long urlId;  // 关联到 Url 表

    @Column(name = "short_code", length = 8)
    private String shortCode;

    @Column(name = "ip_address", length = 45)  // 支持 IPv6
    private String ipAddress;

    @Column(name = "user_agent", length = 1000)
    private String userAgent;

    @Column(name = "referer", length = 500)
    private String referer;

    @Column(name = "accessed_at", nullable = false)
    private LocalDateTime accessedAt;

    // 解析后的信息
    @Column(name = "browser_name", length = 50)
    private String browserName;

    @Column(name = "browser_version", length = 20)
    private String browserVersion;

    @Column(name = "os_name", length = 50)
    private String osName;

    @Column(name = "os_version", length = 20)
    private String osVersion;

    @Column(name = "device_type", length = 20)
    private String deviceType;  // desktop, mobile, tablet

    @Column(name = "country", length = 50)
    private String country;

    @Column(name = "region", length = 50)
    private String region;

    @Column(name = "city", length = 50)
    private String city;
}
