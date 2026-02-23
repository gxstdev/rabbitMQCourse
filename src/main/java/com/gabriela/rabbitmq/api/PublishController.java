package com.gabriela.rabbitmq.api;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class PublishController {

	private final RabbitTemplate rabbitTemplate;
	private final String exchangeName;
	private final String defaultRoutingKey;

	public PublishController(RabbitTemplate rabbitTemplate,
	                         @Value("${app.exchange-name}") String exchangeName,
	                         @Value("${app.routing-key}") String defaultRoutingKey) {
		this.rabbitTemplate = rabbitTemplate;
		this.exchangeName = exchangeName;
		this.defaultRoutingKey = defaultRoutingKey;
	}

	@PostMapping("/publish")
	public ResponseEntity<Map<String, String>> publish(
			@RequestParam(name = "key", required = false) String routingKey,
			@RequestBody String message) {
		final String key = (routingKey == null || routingKey.isBlank()) ? defaultRoutingKey : routingKey;
		rabbitTemplate.convertAndSend(exchangeName, key, message);
		Map<String, String> resp = new HashMap<>();
		resp.put("exchange", exchangeName);
		resp.put("routingKey", key);
		resp.put("message", message);
		return ResponseEntity.accepted().body(resp);
	}

	@GetMapping("/publish")
	public ResponseEntity<Map<String, String>> publishGet(
			@RequestParam String message,
			@RequestParam(name = "key", required = false) String routingKey) {
		final String key = (routingKey == null || routingKey.isBlank()) ? defaultRoutingKey : routingKey;
		rabbitTemplate.convertAndSend(exchangeName, key, message);
		Map<String, String> resp = new HashMap<>();
		resp.put("exchange", exchangeName);
		resp.put("routingKey", key);
		resp.put("message", message);
		return ResponseEntity.accepted().body(resp);
	}
}

