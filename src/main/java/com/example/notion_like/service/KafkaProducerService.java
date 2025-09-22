package com.example.notion_like.service;

import java.util.concurrent.CompletableFuture;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class KafkaProducerService {
    
    private final KafkaTemplate<String, String> kafkaTemplate;

    public void sendMessage(String topic, String message) {
        CompletableFuture<SendResult<String, String>> future = kafkaTemplate.send(topic, message);

        future.whenComplete((result, ex) -> {
            if (ex == null) {
                log.info("消息发送成功: [{}] offset=[{}]", message, result.getRecordMetadata().offset());
            } else {
                log.error("消息发送失败: [{}] 原因: {}", message, ex.getMessage());
            }
        });
    }

    public void sendMessage(String topic, String key, String message) {
        CompletableFuture<SendResult<String, String>> future = kafkaTemplate.send(topic, key, message);

        future.whenComplete((result, ex) -> {
            if (ex == null) {
                log.info("消息发送成功: key=[{}] message=[{}] offset=[{}]", key, message, result.getRecordMetadata().offset());
            } else {
                log.error("消息发送失败: key=[{}] message=[{}] 原因: {}", key, message, ex.getMessage());
            }
        });
    }
}
