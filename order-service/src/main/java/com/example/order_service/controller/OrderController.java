package com.example.order_service.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.order_service.service.KafkaProducerService;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final KafkaProducerService producerService;

    public OrderController(KafkaProducerService producerService) {
        this.producerService = producerService;
    }

    @PostMapping
    public String createOrder(@RequestBody String order) {

        producerService.sendMessage(order);

        return "Commande envoyée à Kafka";
    }
}