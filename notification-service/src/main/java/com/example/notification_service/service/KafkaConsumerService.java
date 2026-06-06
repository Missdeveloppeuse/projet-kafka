package com.example.notification_service.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    @KafkaListener(topics = "commandes-topic", groupId = "notification-group")
    public void consume(String message) {

        System.out.println("Commande reçue : " + message);
    }
}