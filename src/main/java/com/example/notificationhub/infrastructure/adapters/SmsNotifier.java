package com.example.notificationhub.infrastructure.adapters;

import java.util.Map;

import org.springframework.stereotype.Component;

import com.example.notificationhub.domain.ports.NotifierPort;

@Component
public class SmsNotifier implements NotifierPort {

    @Override
    public String getChannelName() {
        return "sms";
    }
    @Override
    public void sendNotification(String eventType, Map<String, Object> payload) {
        // Simulación: imprimir en consola el envío de la notificación por SMS
        System.out.println("SMS enviado al usuario: " + payload.get("user_id") + " con mensaje: " + payload.get("message"));
    }
    
}
