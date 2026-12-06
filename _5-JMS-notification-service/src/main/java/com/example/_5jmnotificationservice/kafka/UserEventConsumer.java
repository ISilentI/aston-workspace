package com.example._5jmnotificationservice.kafka;

import com.example._5jmnotificationservice.event.UserEvent;
import com.example._5jmnotificationservice.service.EmailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class UserEventConsumer {

    private static final Logger log = LoggerFactory.getLogger(UserEventConsumer.class);

    private final EmailService emailService;

    public UserEventConsumer(EmailService emailService) {
        this.emailService = emailService;
    }

    @KafkaListener(topics = "user-events", groupId = "notification-group")
    public void handleUserEvent(UserEvent event) {
        log.info("Получено сообщение из Kafka: {}", event);

        try {
            if ("CREATED".equals(event.operation())) {
                log.info("Отправка письма о создании на {}", event.email());
                emailService.sendSimpleMessage(
                        event.email(),
                        "Добро пожаловать!",
                        "Здравствуйте! Ваш аккаунт на сайте был успешно создан."
                );
            } else if ("DELETED".equals(event.operation())) {
                log.info("Отправка письма об удалении на {}", event.email());
                emailService.sendSimpleMessage(
                        event.email(),
                        "Аккаунт удалён",
                        "Здравствуйте! Ваш аккаунт был удалён."
                );
            }
        } catch (Exception e) {
            log.error("Не удалось отправить письмо для {}: {}", event.email(), e.getMessage());
        }
    }
}