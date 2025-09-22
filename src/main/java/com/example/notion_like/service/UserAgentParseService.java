package com.example.notion_like.service;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.stereotype.Service;

import com.example.notion_like.dto.UrlAccessInfo;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class UserAgentParseService {
    
    public void parseUserAgent(UrlAccessInfo urlAccessInfo){
        String userAgent = urlAccessInfo.getUserAgent();
        if(userAgent == null || userAgent.isEmpty()){
            log.warn("User-Agent 为空，无法解析");
            return;
        }
        log.info("User-Agent: {}", userAgent);

        // 浏览器
        if(userAgent.contains("Chrome")){
            urlAccessInfo.setBrowserName("Chrome");
        } else if(userAgent.contains("Firefox")){
            urlAccessInfo.setBrowserName("Firefox");
        } else if(userAgent.contains("Safari") && !userAgent.contains("Chrome")){
            urlAccessInfo.setBrowserName("Safari");
        } else if(userAgent.contains("Edge")){
            urlAccessInfo.setBrowserName("Edge");
        } else if(userAgent.contains("MSIE") || userAgent.contains("Trident")){
            urlAccessInfo.setBrowserName("Internet Explorer");
        } else {
            urlAccessInfo.setBrowserName("Other");
        }

        // 操作系统
        if(userAgent.contains("Windows NT 10.0")){
            urlAccessInfo.setOsName("Windows 10");
        } else if(userAgent.contains("Windows NT 6.3")){
            urlAccessInfo.setOsName("Windows 8.1");
        } else if(userAgent.contains("Windows NT 6.2")){
            urlAccessInfo.setOsName("Windows 8");
        } else if(userAgent.contains("Windows NT 6.1")){
            urlAccessInfo.setOsName("Windows 7");
        } else if(userAgent.contains("Mac OS X")){
            urlAccessInfo.setOsName("Mac OS X");
            urlAccessInfo.setOsVersion(extractMacVersion(userAgent));
        } else if(userAgent.contains("Linux")){
            urlAccessInfo.setOsName("Linux");
        } else if(userAgent.contains("Android")){
            urlAccessInfo.setOsName("Android");
        } else if(userAgent.contains("iPhone") || userAgent.contains("iPad")){  // iPad 也包含 iPhone 字符串
            urlAccessInfo.setOsName("iOS");
        } else {
            urlAccessInfo.setOsName("Other");
        }
    }
    private String extractMacVersion(String userAgent) {
        Pattern pattern = Pattern.compile("Mac OS X (\\d+[._]\\d+)");
        Matcher matcher = pattern.matcher(userAgent);
        if (matcher.find()) {
            return matcher.group(1).replace("_", ".");
        }
        return null;
    }
}
