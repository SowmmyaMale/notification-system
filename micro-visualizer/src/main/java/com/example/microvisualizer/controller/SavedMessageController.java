
package com.example.microvisualizer.controller;

import com.example.microvisualizer.entity.SavedMessage;
import com.example.microvisualizer.repository.SavedMessageRepository;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class SavedMessageController {

    private final SavedMessageRepository savedMessageRepository;

    public SavedMessageController(
            SavedMessageRepository savedMessageRepository) {
        this.savedMessageRepository = savedMessageRepository;
    }

    @GetMapping("/saved-messages")
    public List<SavedMessage> getSavedMessages() {
        return savedMessageRepository.findAll();
    }
}
