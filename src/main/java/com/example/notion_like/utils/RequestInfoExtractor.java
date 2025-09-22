package com.example.notion_like.utils;

import java.time.LocalDateTime;

import org.springframework.cglib.core.Local;
import org.springframework.stereotype.Component;

import com.example.notion_like.dto.UrlAccessInfo;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class RequestInfoExtractor {
    
    public UrlAccessInfo extract(HttpServletRequest request){
        return UrlAccessInfo.builder()
               .ipAddress(getClientIpAddress(request))
               .userAgent(request.getHeader("USER-AGENT"))
               .referer(request.getHeader("referer"))
               .accessTime(LocalDateTime.now())
               .build();
    }

    private String getClientIpAddress(HttpServletRequest request){
        String[] headers = {
            "X-Forwarded-For",
            "X-Real-IP",
            "Proxy-Client-IP",
            "WL-Proxy-Client-IP",
            "HTTP_X_FORWARDED_FOR",
            "HTTP_X_FORWARDED",
            "HTTP_X_CLUSTER_CLIENT_IP",
            "HTTP_CLIENT_IP",
            "HTTP_FORWARDED_FOR",
            "HTTP_FORWARDED",
            "HTTP_VIA",
            "REMOTE_ADDR"
        };

        for(String header : headers){
            String ip = request.getHeader(header);
            if(ip != null && !ip.isEmpty() && !"unknown".equalsIgnoreCase(ip)){
                if(ip.contains(",")){
                    ip.split(",")[0].trim();
                }
            }
            return ip;
        }
        return request.getRemoteAddr();
    }
}
