package com.kafka.producer.controller;

import com.kafka.producer.service.KafkaConsumerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/kafka")
public class KafkaConsumerController {

    @Autowired
    private KafkaConsumerService kafkaConsumerService;

    @GetMapping("/getCourse")
    public ResponseEntity<String> getCourse() {
        String response = kafkaConsumerService.getMessage();
        return new ResponseEntity<String>(response, HttpStatus.OK);

    }
}
