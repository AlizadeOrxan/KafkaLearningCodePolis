package com.ltc.kafkalearningcodepolis.service;

import com.ltc.kafkalearningcodepolis.entity.Order;
import com.ltc.kafkalearningcodepolis.entity.Student;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

@Service

public class StudentConsumer {
    @KafkaListener(topics = "student-topic", groupId = "group1") // burda meselen topice avernus-ltc'de yaza bilerik
    public void consume(Student student) {

        System.out.println("_________________________");

        System.out.println("Kafka mesaji aldi ve servere yazdi "+"\n " + student.getId() + " \n " + student.getName() + " \n " + student.getAge());

        System.out.println("_________________________");

    }

    @KafkaListener(topics = "student-topic", groupId = "group2")
    public void consumeOrder(@Payload(required = false) Order order){
        if (order == null) {
            System.out.println("Order is null");
            return;
        }
        System.out.println("_________________________");

        System.out.println("Kafka mesaji aldi ve servere yazdi "+"\n " + order.getId() + " \n " + order.getName()+ " \n ");

        System.out.println("_________________________");
    }
}
