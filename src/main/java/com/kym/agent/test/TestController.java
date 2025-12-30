package com.kym.agent.test;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * TestController
 *
 * @author 김영민
 * @since 25. 12. 30.
 */
@RestController
@RequiredArgsConstructor
public class TestController {

    private final TestProducer producer;

    @GetMapping("/api/test")
    public String test(@RequestParam("msg") String msg) {
        producer.sendMessage(msg);
        return "카프카로 메시지 전송 완료: " + msg;
    }
}
