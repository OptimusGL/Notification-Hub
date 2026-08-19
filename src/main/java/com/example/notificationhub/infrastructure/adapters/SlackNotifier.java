package com.example.notificationhub.infrastructure.adapters;

import java.util.Map;

import org.springframework.stereotype.Component;

import com.example.notificationhub.domain.ports.NotifierPort;

@Component
public class SlackNotifier implements NotifierPort {

    @Override
    public String getChannelName() {
        return "slack";
    }
    
    @Override
    public void sendNotification(String eventType, Map<String, Object> payload) {
        // Simulación: Enviar POST a webhook Slack con el payload
        System.out.println("Slack -> " + payload.get("message"));
    }
    
}
