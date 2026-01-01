package com.itheima.consumer.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FanoutConfiguration {
    @Bean//创建交换机
    public FanoutExchange fanoutConfiguration1(){
        // return new FanoutExchange("hmall.fanout1");
        return ExchangeBuilder.fanoutExchange("hmall.fanout10").build();
    }
    @Bean//创建队列
    public Queue fanoutQueue10(){
        //return new Queue("fanout.queue10");
        return QueueBuilder.durable("fanout.queue10").build();
    }

    @Bean//创建队列
    public Queue fanoutQueue20(){
        //return new Queue("fanout.queue10");
        return QueueBuilder.durable("fanout.queue20").build();
    }
    @Bean//创建绑定关系
    public Binding fanoutBinding10(){
        return BindingBuilder.bind(fanoutQueue10()).to(fanoutConfiguration1());
    }
    @Bean//创建绑定关系
    public Binding fanoutBinding20(){
        return BindingBuilder.bind(fanoutQueue20()).to(fanoutConfiguration1());
    }


    @Bean//创建绑定关系
    public Binding fanoutBinding21(){
        return BindingBuilder.bind(fanoutQueue20()).to(fanoutConfiguration1());
    }

}
