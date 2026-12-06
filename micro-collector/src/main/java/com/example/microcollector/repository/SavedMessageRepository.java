package com.example.microcollector.repository;

import com.example.microcollector.entity.SavedMessage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SavedMessageRepository
        extends JpaRepository<SavedMessage, Long> {
}