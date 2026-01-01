package com.itheima.publisher;


import org.junit.jupiter.api.Test;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
class PublisherApplicationTest {
    @Autowired
    private RabbitTemplate rabbitTemplate;
    @Test
    public void testSimpledQueue(){
       // rabbitTemplate.convertAndSend("simple.queue","hello,rabbitmq");
         rabbitTemplate.convertAndSend("simple.queue","吉航程日陈注");


    }
    @Test
    public void testworkQueue(){
        // rabbitTemplate.convertAndSend("simple.queue","hello,rabbitmq");
        String message = "work.queue";
        for (int i = 1; i <= 50; i++) {
            rabbitTemplate.convertAndSend("work.queue",message+i);
        }
    }
    @Test
    public void testFanoutQueue(){
        // rabbitTemplate.convertAndSend("simple.queue","hello,rabbitmq");
        String exchangeName= "hmall.fanout";
        String message = "陈注是舞蹈生诶嘻嘻";
        rabbitTemplate.convertAndSend(exchangeName,"",message);
    }
    @Test
    public void testdirectQueue(){
        // rabbitTemplate.convertAndSend("simple.queue","hello,rabbitmq");
        String exchangeName= "hmall.direct";
        String message = "陈注是舞蹈生诶嘻嘻";
        rabbitTemplate.convertAndSend(exchangeName,"blue",message);
    }
    @Test
    public void testdirectQueue2(){
        // rabbitTemplate.convertAndSend("simple.queue","hello,rabbitmq");
        String exchangeName= "hmall.direct";
        String message = "陈注是舞蹈生诶嘻嘻";
        rabbitTemplate.convertAndSend(exchangeName,"yellow",message);
    }
    @Test
    public void testtopicQueue1(){
        // rabbitTemplate.convertAndSend("simple.queue","hello,rabbitmq");
        String exchangeName= "hmall.topic";
        String message = "陈注是舞蹈生诶嘻嘻";
        rabbitTemplate.convertAndSend(exchangeName,"china.x",message);
    }
    @Test
    public void testtopicQueue2(){
        // rabbitTemplate.convertAndSend("simple.queue","hello,rabbitmq");
        String exchangeName= "hmall.topic";
        String message = "陈注是舞蹈生诶嘻嘻";
        rabbitTemplate.convertAndSend(exchangeName,"x.news",message);
    }
    @Test
    public void testtopicQueue3(){
        // rabbitTemplate.convertAndSend("simple.queue","hello,rabbitmq");
        String exchangeName= "topic.exchange";
        String message = "陈注是舞蹈生诶嘻嘻";
        rabbitTemplate.convertAndSend(exchangeName,"china.1",message);
    }

    @Test
    public void testtopicQueue4(){
        Map<String,Object> map = new HashMap<>();
        map.put("name","陈注");
        map.put("age",18);
        map.put("舞蹈生","骚货");
        rabbitTemplate.convertAndSend("chenzhu.queue",map);



    }
}



