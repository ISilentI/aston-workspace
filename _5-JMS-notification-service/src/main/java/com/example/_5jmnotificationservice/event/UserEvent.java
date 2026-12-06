package com.example._5jmnotificationservice.event;

public record UserEvent(
        String email,
        String operation
) {}