package com.gabriela.rabbitmq.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    @Bean
    public Queue demoQueue(@Value("${app.queue-name}") String queueName) {
        // Fila durável (sobrevive reinícios do broker), sem exclusividade e não auto-delete
        return new Queue(queueName, true, false, false);
    }

	@Bean
	public DirectExchange demoExchange(@Value("${app.exchange-name}") String exchangeName) {
		// Exchange direta (roteamento por routing key exata), durável
		return new DirectExchange(exchangeName, true, false);
	}

	@Bean
	public Binding demoBinding(Queue demoQueue,
	                           DirectExchange demoExchange,
	                           @Value("${app.routing-key}") String routingKey) {
		// Vincula a fila à exchange com a routing key desejada
		return BindingBuilder.bind(demoQueue).to(demoExchange).with(routingKey);
	}
}

