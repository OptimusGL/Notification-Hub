package com.example.notificationhub.domain.ports;

import java.util.Map;

public interface NotifierPort {

    public String getChannelName();
    void sendNotification(String eventType, Map<String, Object> payload);

}
