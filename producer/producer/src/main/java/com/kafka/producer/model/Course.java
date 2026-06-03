package com.kafka.producer.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
@AllArgsConstructor
public class Course {
    private String courseId;
    private String courseName;
    private String courseDescription;
    private Double coursePrice;
}