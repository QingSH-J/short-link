package com.example.notion_like.service;

import org.springframework.stereotype.Service;

import com.example.notion_like.entity.LogTest;
import com.example.notion_like.repo.LogTestRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LogTestService {
    
    private final LogTestRepo logTestRepo;

    public void saveLog(String message) {
        LogTest log = new LogTest();
        log.setMessage(message);
        logTestRepo.save(log);
    }
}
