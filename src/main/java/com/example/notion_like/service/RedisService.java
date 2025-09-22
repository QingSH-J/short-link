package com.example.notion_like.service;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RedisService {
    final private RedisTemplate<String, String> redisTemplate;
    private static final String URL_PREFIX = "storturl:";
    private static final Long URL_TTL = 3600L;

    public void cacheUrl(String shortCode, String originalUrl){
        String key = URL_PREFIX + shortCode;
        redisTemplate.opsForValue().set(key, originalUrl);
        redisTemplate.expire(key, URL_TTL, java.util.concurrent.TimeUnit.SECONDS);
    }

    public String getCacheUrl(String shortCode){
        String key = URL_PREFIX + shortCode;
        return redisTemplate.opsForValue().get(key);
    }

    public void removeCacheUrl(String shortCode){
        String key = URL_PREFIX + shortCode;
        redisTemplate.delete(key);
    }
}
