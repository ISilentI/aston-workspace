package com.example._5jmnotificationservice.controller;


import com.example._5jmnotificationservice.service.EmailService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {
    private final EmailService emailService;

    public NotificationController(EmailService emailService) {
        this.emailService = emailService;
    }

    @PostMapping("/send")
    public void sendNotification(@Valid @RequestBody NotificationRequest request) {
        emailService.sendSimpleMessage(request.to(), request.subject(), request.text());
    }

    public record NotificationRequest(
            @Email @NotBlank String to,
            @NotBlank String subject,
            @NotBlank String text
    ) {}
}