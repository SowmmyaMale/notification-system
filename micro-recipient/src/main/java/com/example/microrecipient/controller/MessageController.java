
package com.example.microrecipient.controller;

import com.example.microrecipient.service.MessageStorageService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class MessageController {

    private static final Logger logger =
            LoggerFactory.getLogger(MessageController.class);

    private final MessageStorageService storageService;

    public MessageController(MessageStorageService storageService) {
        this.storageService = storageService;
    }

    @GetMapping("/message")
    public List<String> getMessages() {

        logger.info("GET /message endpoint called");

        List<String> messages =
                storageService.getAndClearMessages();

        logger.info("Returning {} messages", messages.size());

        return messages;
    }
}
