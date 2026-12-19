package com.paypal.notification_service.kafka;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.paypal.notification_service.entity.Notification;
import com.paypal.notification_service.entity.Transaction;
import com.paypal.notification_service.repository.NotificationRepository;
import org.springframework.cglib.core.Local;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.io.DataInput;
import java.time.LocalDateTime;

@Component
public class KafkaConsumer {

    private final NotificationRepository notificationRepository;

    private final ObjectMapper objectMapper;


    public KafkaConsumer(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
        this.objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

    }

    @KafkaListener(topics = "txn-initiated", groupId = "notification-group")
    public void listener(Transaction transaction) throws JsonProcessingException {

        System.out.println("📥 Received transaction: " + transaction);

        Notification notification = new Notification();
        notification.setUserID(transaction.getSenderId());
        notification.setMessage("💰 ₹" + transaction.getAmount() + " received from user " + transaction.getSenderId());
        notification.setSentAt(LocalDateTime.now());


        notificationRepository.save(notification);
        System.out.println("✅ Notification saved: " + notification);



    }

}
