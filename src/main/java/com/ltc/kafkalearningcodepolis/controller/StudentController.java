package com.ltc.kafkalearningcodepolis.controller;

import com.ltc.kafkalearningcodepolis.entity.Order;
import com.ltc.kafkalearningcodepolis.entity.Student;
import com.ltc.kafkalearningcodepolis.service.StudentProducer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class StudentController {
    private final StudentProducer studentProducer;


    public StudentController(StudentProducer studentProducer) {
        this.studentProducer = studentProducer;
    }


    @PostMapping("/student")
    public ResponseEntity<String> post(@RequestBody Student student) {
        studentProducer.sendStudent(student);
        return ResponseEntity.ok("Student added successfully");
    }

    @PostMapping("/order")
    public ResponseEntity<String> post(@RequestBody Order order) {
        studentProducer.sendOrder(order);
        return ResponseEntity.ok("Order added successfully");
    }





}
