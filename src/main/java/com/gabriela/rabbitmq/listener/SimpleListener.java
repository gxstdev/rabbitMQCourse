package com.gabriela.rabbitmq.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Component
public class SimpleListener {

    private static final Logger logger = LoggerFactory.getLogger(SimpleListener.class);

    //dentro ${} é uma referencia a uma variavel de ambiente dentro do arquivo 'application.yml'
    @RabbitListener(queues = "${app.queue-name}")
    public void handleMessage(@Payload String message) {
        logger.info("Mensagem recebida da fila: {}", message);
        teste();
    }

    public void teste() {
        System.out.println("conseguiu entender alguma coisa hj sobre rabbit");
    }
}

