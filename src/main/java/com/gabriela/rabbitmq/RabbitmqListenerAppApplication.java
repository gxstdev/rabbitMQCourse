package com.gabriela.rabbitmq;

import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@EnableRabbit
@SpringBootApplication
public class RabbitmqListenerAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(RabbitmqListenerAppApplication.class, args);
    }
}

