package org.example._5jms.event;

public record UserEvent(
        String email,
        String operation
) {}