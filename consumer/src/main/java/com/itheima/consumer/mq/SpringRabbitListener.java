package com.itheima.consumer.mq;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.ExchangeTypes;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Map;

@Component
@Slf4j
public class SpringRabbitListener {
    @RabbitListener(queues = "simple.queue")
    public void onMessage(String message) {
        log.info("接收到消息：{}", message);
    }

    @RabbitListener(queues = "work.queue")
    public void Message(String message) throws InterruptedException {
        System.out.println("消费者1接受到消息:"+message+","+ LocalDateTime.now());
        Thread.sleep(25);
    }
    @RabbitListener(queues = "work.queue")
    public void Message1(String message) throws InterruptedException {
        System.err.println("消费者2222接受到消息:"+message+","+ LocalDateTime.now());
        Thread.sleep(200);
    }

    @RabbitListener(queues = "fanout.queue1")
    public void getFanoutMessage1(String message)  {
        log.info("接受到消息1：{}", message);

    }
    @RabbitListener(queues = "fanout.queue2")
    public void getFanoutMessage2(String message) {
        log.info("接受到消息2：{}", message);

    }
    @RabbitListener(queues = "direct.queue1")
    public void getdirectMessage1(String message) {
        log.info("接受到消息蓝色舞蹈服：{}", message);

    }
    @RabbitListener(queues = "direct.queue2")
    public void getdirectMessage2(String message) {
        log.info("接受到消息黄色舞蹈服：{}", message);

    }
    @RabbitListener(queues = "topic.queue1")
    public void gettopicMessage1(String message) {
        log.info("china.#：{}", message);

    }
    @RabbitListener(queues = "topic.queue2")
    public void gettopicMessage2(String message) {
        log.info("#.news：{}", message);

    }

    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(value = "topic.queue3"),
            exchange = @Exchange(value = "topic.exchange", type = ExchangeTypes.TOPIC),
            key = {"user.#", "china.#"}
    ))
    public void gettopicMessage3(String message) {
        log.info("topic.queue3：{}", message);

    }
@RabbitListener(queues = "chenzhu.queue")
    public void getChenZhuMessage( Map<String,Object> map) {
        log.info("chenzhu.queue：{}", map);

    }




}



