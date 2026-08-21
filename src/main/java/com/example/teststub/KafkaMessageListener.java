package com.example.teststub;


import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;

@Service
public class KafkaMessageListener {

    private final KafkaMessageRepository repository;
    private final ObjectMapper objectMapper;

    public KafkaMessageListener(
            KafkaMessageRepository repository,
            ObjectMapper objectMapper) {

        this.repository = repository;
        this.objectMapper = objectMapper;
    }

    @KafkaListener(
            topics = "test-topic",
            groupId = "kafka-stub-group"
    )
    public void listen(String message) {

        try {

            KafkaMessageDto dto =
                    objectMapper.readValue(message, KafkaMessageDto.class);

            KafkaMessageEntity entity = new KafkaMessageEntity();

            entity.setMsgId(dto.getMsg_id());
            entity.setFullName(dto.getFull_name());
            entity.setInn(dto.getInn());
            entity.setTime(LocalDateTime.now());

            repository.save(entity);

            System.out.println(
                    "Сообщение сохранено в БД: " + dto.getMsg_id()
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
