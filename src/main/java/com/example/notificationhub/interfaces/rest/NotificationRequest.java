package com.example.notificationhub.interfaces.rest;

import java.util.*;

import lombok.Data;

@Data
public class NotificationRequest {
    
    private String eventType;
    private List<String> channels;
    private Map<String, Object> payload;
    
}
