package com.example.notificationhub.application;

import com.example.notificationhub.domain.ports.NotifierPort;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class NotificationDispatcher {

    private final Map<String, NotifierPort> registry;

    public NotificationDispatcher(List<NotifierPort> notifiers) {
        this.registry = notifiers.stream()
            .collect(Collectors.toMap(NotifierPort::getChannelName, n -> n));
    }

    public void dispatch(String eventType, List<String> channels, Map<String,Object> payload) {
        for (String channel : channels) {
            NotifierPort notifier = registry.get(channel);
            if (notifier != null) {
                try {
                    notifier.sendNotification(eventType, payload);
                } catch (Exception e) {
                    System.err.println("Error en canal " + channel + ": " + e.getMessage());
                }
            }
        }
    }

}