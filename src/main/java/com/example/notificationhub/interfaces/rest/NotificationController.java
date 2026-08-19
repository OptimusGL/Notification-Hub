package com.example.notificationhub.interfaces.rest;

import com.example.notificationhub.application.NotificationDispatcher;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/notifications")
public class NotificationController {

    private final NotificationDispatcher dispatcher;

    public NotificationController(NotificationDispatcher dispatcher) {
        this.dispatcher = dispatcher;
    }

    @PostMapping("/dispatch")
    public ResponseEntity<?> dispatch(@RequestBody NotificationRequest request) {
        dispatcher.dispatch(request.getEventType(), request.getChannels(), request.getPayload());
        return ResponseEntity.ok(
            java.util.Map.of("status", "success", "dispatched_to", request.getChannels())
        );
    }
}