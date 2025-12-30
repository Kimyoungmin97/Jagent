package com.kym.agent.test;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

/**
 * TestConsumer
 *
 * @author 김영민
 * @since 25. 12. 30.
 */
@Service
@Slf4j
public class TestConsumer {

    // "ai.task.request" 토픽에 메시지가 오면 이 메서드가 실행됨
    @KafkaListener(topics = "ai.task.request", groupId = "jagent-group")
    public void consume(String message) {
        log.info("Consumed message: {}", message);
    }
}
