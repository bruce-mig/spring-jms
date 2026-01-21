package com.github.bruce_mig.spring_jms;

import jakarta.jms.Queue;
import org.apache.activemq.artemis.jms.client.ActiveMQQueue;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JmsConfig {

    @Bean
    public Queue orderQueue() {
        return new ActiveMQQueue("order-queue");
    }

    @Bean
    public Queue notificationQueue() {
        return new ActiveMQQueue("notification-queue");
    }
}
