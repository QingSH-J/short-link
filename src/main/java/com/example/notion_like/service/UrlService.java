package com.example.notion_like.service;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.notion_like.dto.CreateUrlRequest;
import com.example.notion_like.dto.CreateUrlResponse;
import com.example.notion_like.dto.UrlAccessInfo;
import com.example.notion_like.entity.Url;
import com.example.notion_like.entity.UrlAccessLog;
import com.example.notion_like.entity.User;
import com.example.notion_like.repo.UrlAccessLogRepo;
import com.example.notion_like.repo.UrlRepo;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UrlService {
    private final UrlRepo urlRepo;
    private final UrlAccessLogRepo urlAccessLogRepo;
    private final RedisService redisService;
    private final KafkaProducerService kafkaProducerService;
    private final UserAgentParseService userAgentParseService;
    private static final String BASE62_CHARS = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
    private static final String DOMAIN = "https://myshort.com/";
    @Transactional
    public CreateUrlResponse createUrl(CreateUrlRequest request, Long userId, UrlAccessInfo accessInfo) {
        Url url = new Url();
        url.setCreatedAt(LocalDateTime.now());
        url.setOriginalUrl(request.getOriginalUrl());
        url.setUserId(userId);
        Url savedUrl = urlRepo.save(url);

    
        String shortCode = encodeToBase62(savedUrl.getId());

        savedUrl.setShortCode(shortCode);
        urlRepo.save(savedUrl);

        redisService.cacheUrl(shortCode, savedUrl.getOriginalUrl());

        // 记录accesslog
        RecordUrlAccessLog(savedUrl, accessInfo);

        // 发送kafka消息
        String eventMessage = String.format("{\"shortCode\":\"%s\",\"originalUrl\":\"%s\",\"userId\":%d}",
                                      shortCode, request.getOriginalUrl(), userId);
        kafkaProducerService.sendMessage("urls-events", shortCode, eventMessage);


        return new CreateUrlResponse(
            shortCode,
            DOMAIN + shortCode,
            savedUrl.getOriginalUrl(),
            savedUrl.getCreatedAt()
        );
    }

    public String getOriginalUrl(String shortCode){
        String cacheUrl = redisService.getCacheUrl(shortCode);
        if(cacheUrl != null){
            return cacheUrl;
        }
        Optional<Url> urlOpt = urlRepo.findByShortCode(shortCode);
        if(urlOpt.isPresent()){
            Url url = urlOpt.get();
            if(url.getExpireTime() != null && url.getExpireTime().isBefore(LocalDateTime.now())){
                return null; // URL已过期
            }
            redisService.cacheUrl(shortCode, url.getOriginalUrl());
            return url.getOriginalUrl();
        } else {
            return null; // 未找到对应的URL
        }
    }



    private String encodeToBase62(Long num) {
        if (num == 0) {
            return "0";
        }
        
        StringBuilder encoded = new StringBuilder();
        while (num > 0) {
            encoded.insert(0, BASE62_CHARS.charAt((int) (num % 62)));
            num = num / 62;
        }
        
        // 确保至少6位长度，不足的前面补0
        while (encoded.length() < 6) {
            encoded.insert(0, "0");
        }
        
        return encoded.toString();
    }

    private void RecordUrlAccessLog(Url url, UrlAccessInfo accessInfo) {
        userAgentParseService.parseUserAgent(accessInfo);

        UrlAccessLog log = new UrlAccessLog();
        log.setUrlId(url.getId());
        log.setShortCode(url.getShortCode());
        log.setIpAddress(accessInfo.getIpAddress());
        log.setUserAgent(accessInfo.getUserAgent());
        log.setReferer(accessInfo.getReferer());
        log.setAccessedAt(LocalDateTime.now());
        log.setBrowserName(accessInfo.getBrowserName());
        log.setBrowserVersion(accessInfo.getBrowserVersion());
        log.setOsName(accessInfo.getOsName());
        log.setOsVersion(accessInfo.getOsVersion());
        log.setDeviceType(accessInfo.getDeviceType());
        log.setCountry(accessInfo.getCountry());
        log.setRegion(accessInfo.getRegion());

        urlAccessLogRepo.save(log);

        // 发送kafka消息（尚未完成）
    }

}

