package com.example.notion_like.dto;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UrlAccessInfo {
    private String ipAddress;
    private String userAgent;
    private String referer;
    private String browserName;
    private String browserVersion;
    private String osName;
    private String osVersion;
    private String deviceType;
    private String country;
    private String region;
    private String city;
    private LocalDateTime accessTime;
}