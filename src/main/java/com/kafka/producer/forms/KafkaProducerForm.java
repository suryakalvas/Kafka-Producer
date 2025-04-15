package com.kafka.producer.forms;

import java.util.UUID;

public class KafkaProducerForm {

	private String message;
	private String requestId=UUID.randomUUID().toString();
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getRequestId() {
		return requestId;
	}
	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}
	@Override
	public String toString() {
		return "KafkaProducerForm [message=" + message + ", requestId=" + requestId + "]";
	}
	
}
