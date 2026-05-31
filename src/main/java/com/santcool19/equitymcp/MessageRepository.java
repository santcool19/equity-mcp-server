package com.santcool19.equitymcp;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {
    List<Message> findByRecipientAndDeliveredFalse(String recipient);

    @Transactional
    @Modifying
    @Query("update Message m set m.delivered = true where m.id = ?1")
    void markDelivered(Long id);
}

