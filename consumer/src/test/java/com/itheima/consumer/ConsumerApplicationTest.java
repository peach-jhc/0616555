package com.itheima.consumer;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import static org.junit.jupiter.api.Assertions.*;
@Component
class ConsumerApplicationTest {
    @RabbitListener(queues = "simple.queue")
    public void receive(String message) {
        System.out.println("接收到的消息：" + message);
    }

}