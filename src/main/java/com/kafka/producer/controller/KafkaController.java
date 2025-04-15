package com.kafka.producer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kafka.producer.forms.KafkaProducerForm;
import com.kafka.producer.service.KafkaProducerService;

@RestController
@RequestMapping(value="/producer")
public class KafkaController {
	
	@Autowired
	private KafkaProducerService kafkaProducerService;

	@PostMapping(value="/send")
	public void producingMessage(@RequestBody KafkaProducerForm producerForm) {
		kafkaProducerService.sendMessage("test-topic", producerForm.toString());
	}
}
