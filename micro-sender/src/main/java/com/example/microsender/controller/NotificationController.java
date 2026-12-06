
package com.example.microsender.controller;

import com.example.microsender.config.RabbitMQConfig;
import com.example.microsender.dto.NotificationRequest;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class NotificationController {

    private static final Logger logger =
            LoggerFactory.getLogger(NotificationController.class);

    private final RabbitTemplate rabbitTemplate;
    private final Counter notificationsSentCounter;

    public NotificationController(
            RabbitTemplate rabbitTemplate,
            MeterRegistry meterRegistry) {

        this.rabbitTemplate = rabbitTemplate;

        this.notificationsSentCounter = Counter.builder("notifications_sent")
                .description("Total number of notifications sent to RabbitMQ")
                .register(meterRegistry);
    }

    @PostMapping("/notification")
    public ResponseEntity<String> sendNotification(
            @RequestBody NotificationRequest request) {

        logger.info("Notification received from user: {}",
                request.user());

        rabbitTemplate.convertAndSend(
                RabbitMQConfig.QUEUE_NAME,
                request.message()
        );

        notificationsSentCounter.increment();

        logger.info("Message sent to RabbitMQ: {}",
                request.message());

        return ResponseEntity.ok("Notification sent successfully");
    }
}
