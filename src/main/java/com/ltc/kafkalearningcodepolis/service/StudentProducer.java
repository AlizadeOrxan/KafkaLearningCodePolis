package com.ltc.kafkalearningcodepolis.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.logging.Logger;


@Service
public class StudentProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private String TOPIC = "student-topic";
    private final String Order_topic = "order-topic";


    public StudentProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;

    }

    public void sendStudent(Object student) {
        System.out.println("Producing student -> " + student);
        kafkaTemplate.send(TOPIC, student);
    }
    public void sendOrder(Object order) {
        System.out.println("Producing order -> " + order);
        kafkaTemplate.send(TOPIC,  order);

    }


}
