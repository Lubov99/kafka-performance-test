package com.example.teststub;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KafkaMessageRepository
        extends JpaRepository<KafkaMessageEntity, Long> {
}