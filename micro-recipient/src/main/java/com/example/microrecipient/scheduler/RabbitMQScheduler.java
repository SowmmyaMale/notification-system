
package com.example.microrecipient.scheduler;

import com.example.microrecipient.config.RabbitMQConfig;
import com.example.microrecipient.service.MessageStorageService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class RabbitMQScheduler {

    private static final Logger logger =
            LoggerFactory.getLogger(RabbitMQScheduler.class);

    private final RabbitTemplate rabbitTemplate;
    private final MessageStorageService storageService;

    public RabbitMQScheduler(
            RabbitTemplate rabbitTemplate,
            MessageStorageService storageService) {

        this.rabbitTemplate = rabbitTemplate;
        this.storageService = storageService;
    }

    @Scheduled(fixedRate = 5000)
    public void receiveMessages() {

        logger.info("Checking RabbitMQ for one new message");

        String message = (String) rabbitTemplate.receiveAndConvert(
                RabbitMQConfig.QUEUE_NAME);

        if (message != null) {
            storageService.addMessage(message);
            logger.info("Message collected: {}", message);
        }
    }
}
