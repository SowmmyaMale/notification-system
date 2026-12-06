
package com.example.microvisualizer.repository;

import com.example.microvisualizer.entity.SavedMessage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SavedMessageRepository
        extends JpaRepository<SavedMessage, Long> {
}
