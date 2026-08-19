package com.example.notificationhub.infrastructure.adapters;

import java.util.Map;

import com.example.notificationhub.domain.ports.NotifierPort;
import org.springframework.stereotype.Component;

@Component
public class EmailNotifier implements NotifierPort {

    @Override
    public String getChannelName() {
        return "email";
    }
    
    @Override
    public void sendNotification(String eventType, Map<String, Object> payload) {
        // Simulación: imprimir en consola el envío de la notificación por correo electrónico
        System.out.println("Email enviado a: " + payload.get("email") + " con mensaje: " + payload.get("message"));
    }
}
