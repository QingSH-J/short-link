package com.example.notion_like.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;
import org.springframework.kafka.support.Acknowledgment;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class KafkaConsumerService {
    
    private final LogTestService logTestService;
    @KafkaListener(topics = "urls-events", groupId = "notion-like-group")
    public void listen(@Payload String message,
                       @Header(KafkaHeaders.RECEIVED_TOPIC) String topic,
                       @Header(KafkaHeaders.RECEIVED_PARTITION) int partition,
                       @Header(KafkaHeaders.OFFSET) long offset,
                       Acknowledgment acknowledgment) {
        try{
            log.info("Received message: topic=[{}] partition=[{}] offset=[{}] message=[{}]", topic, partition, offset, message);
            processMessage(message);
            acknowledgment.acknowledge();
        } catch (Exception e) {
            log.error("Error processing message: {}", e.getMessage());
            throw e;
        }

    }

    void processMessage(String message){
        //
        logTestService.saveLog(message);
        log.info("Processing message: {}", message);
    }
}
