package com.kafka.producer.service;

import com.kafka.producer.model.Course;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    private String message;

    @KafkaListener(topics = "Iconic", groupId = "course-groupId")
    public void ConsumeMessage(Course course) {
        message = course + " Course message received from Kafka topic successfully!";
    }

    public String getMessage() {
        return message;
    }
}
