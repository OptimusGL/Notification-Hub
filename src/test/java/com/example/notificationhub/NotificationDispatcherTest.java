package com.example.notificationhub;

import com.example.notificationhub.application.NotificationDispatcher;
import com.example.notificationhub.domain.ports.NotifierPort;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.mockito.Mockito.*;

class NotificationDispatcherTest {

    @Test
    void deberiaRutearHaciaLosCanalesExistentesEIgnorarLosDesconocidos() {
        // Arrange: Se crean mocks manuales de la interfaz puerto
        NotifierPort emailMock = mock(NotifierPort.class);
        NotifierPort slackMock = mock(NotifierPort.class);

        when(emailMock.getChannelName()).thenReturn("email");
        when(slackMock.getChannelName()).thenReturn("slack");

        // Se instancia el dispatcher inyectando los mocks
        NotificationDispatcher dispatcher = new NotificationDispatcher(List.of(emailMock, slackMock));

        Map<String, Object> payload = new HashMap<>();
        payload.put("message", "Test");

        // Act: Despachado a un canal válido, uno inválido ("telegram") y otro válido
        dispatcher.dispatch("ALERT", List.of("email", "telegram", "slack"), payload);

        // Assert: Se verificó la llamada a los notificadores reales y no hubo caídas por telegram
        verify(emailMock, times(1)).sendNotification("ALERT", payload);
        verify(slackMock, times(1)).sendNotification("ALERT", payload);
    }
}
