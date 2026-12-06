
package com.example.microcollector.scheduler;

import com.example.microcollector.client.RecipientClient;
import com.example.microcollector.entity.SavedMessage;
import com.example.microcollector.repository.SavedMessageRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CollectorScheduler {

    private static final Logger logger =
            LoggerFactory.getLogger(CollectorScheduler.class);

    private final RecipientClient recipientClient;
    private final SavedMessageRepository savedMessageRepository;

    public CollectorScheduler(
            RecipientClient recipientClient,
            SavedMessageRepository savedMessageRepository) {

        this.recipientClient = recipientClient;
        this.savedMessageRepository = savedMessageRepository;
    }

//    @Scheduled(fixedRate = 10000)
      @Scheduled(fixedRateString = "#{5L * ${COLLECTOR_REPLICAS:3} * 1000L}")
    public void collectMessages() {

        logger.info("Collector scheduler started");

        List<String> messages = recipientClient.getMessages();

        if (messages != null && !messages.isEmpty()) {

            String message = messages.get(0);

            savedMessageRepository.save(new SavedMessage(message));

            logger.info("Saved one message to PostgreSQL: {}", message);

        } else {
            logger.info("No messages available");
        }
    }
}
