package com.kafka.producer.service;

import com.kafka.producer.model.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

    @Autowired
    private KafkaTemplate<String, Course> kafkaTemplate;

    public String sendCourseMessage(Course course) {
        kafkaTemplate.send("Iconic", "course", course);
        return "Course message sent to Kafka topic successfully!";
    }
}
