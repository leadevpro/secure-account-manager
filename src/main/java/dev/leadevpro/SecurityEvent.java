package dev.leadevpro;

import java.time.LocalDateTime;

public class SecurityEvent {

    private final LocalDateTime timestamp;
    private final String username;
    private final String eventType;

    public SecurityEvent(
            String username,
            String eventType
    ) {
        this.timestamp = LocalDateTime.now();
        this.username = username;
        this.eventType = eventType;
    }

    @Override
    public String toString() {
        return timestamp
                + " | "
                + username
                + " | "
                + eventType;
    }
}
