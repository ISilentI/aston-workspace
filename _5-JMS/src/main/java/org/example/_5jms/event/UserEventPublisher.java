package org.example._5jms.event;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class UserEventPublisher {
    private final KafkaTemplate<String, UserEvent> kafkaTemplate;

    public UserEventPublisher(KafkaTemplate<String, UserEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishUserCreated(String email) {
        kafkaTemplate.send("user-events", email, new UserEvent(email, "CREATED"));
    }

    public void publishUserDeleted(String email) {
        kafkaTemplate.send("user-events", email, new UserEvent(email, "DELETED"));
    }
}