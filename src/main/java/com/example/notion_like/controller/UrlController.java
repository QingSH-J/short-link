package com.example.notion_like.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.notion_like.dto.CreateUrlRequest;
import com.example.notion_like.dto.CreateUrlResponse;
import com.example.notion_like.dto.UrlAccessInfo;
import com.example.notion_like.service.UrlService;
import com.example.notion_like.utils.RequestInfoExtractor;
import com.example.notion_like.entity.User;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/urls")
@RequiredArgsConstructor
public class UrlController {
    private final UrlService urlService;
    private final RequestInfoExtractor requestInfoExtractor;
    
    @PostMapping("/short")
    public ResponseEntity<CreateUrlResponse> postMethodName(@Valid @RequestBody CreateUrlRequest request, HttpServletRequest httpServletRequest) {
        // 从 Spring Security 上下文获取当前认证用户
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User currentUser = (User) authentication.getPrincipal();

        UrlAccessInfo accessInfo = requestInfoExtractor.extract(httpServletRequest);
        CreateUrlResponse response = urlService.createUrl(request, currentUser.getId(), accessInfo);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirectToOriginalUrl(@PathVariable String shortCode) {
        String originalUrl = urlService.getOriginalUrl(shortCode);
        if(originalUrl == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(302).header("Location", originalUrl).build();
    }
}
