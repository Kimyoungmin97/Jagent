package com.kym.agent.test;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

/**
 * TestProducer
 *
 * @author 김영민
 * @since 25. 12. 30.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class TestProducer {

    private final KafkaTemplate< String, String > kafkaTemplate;

    public void sendMessage(String message) {
        log.info("Produce message: {}", message);
        // "ai.task.request"라는 토픽으로 메시지를 전송
        kafkaTemplate.send("ai.task.request", message);
    }
}