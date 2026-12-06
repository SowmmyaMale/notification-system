
package com.example.microrecipient.service;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

@Service
public class MessageStorageService {

    private final ConcurrentLinkedQueue<String> messages =
            new ConcurrentLinkedQueue<>();

    public void addMessage(String message) {
        messages.add(message);
    }

    public List<String> getAndClearMessages() {

        String message = messages.poll();

        if (message == null) {
            return List.of();
        }

        return List.of(message);
    }
}
