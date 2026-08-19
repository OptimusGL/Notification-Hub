package com.example.notificationhub.domain.model;

import java.util.Map;

public class NotificationEvent {
    private String eventType;
    private Map<String, Object> payload;

    public NotificationEvent(String eventType, Map<String, Object> payload) {
        this.eventType = eventType;
        this.payload = payload;
    }

    public String getEventType() {
        return eventType;
    }

    public Map<String, Object> getPayload() {
        return payload;
    }
}
    