package com.example.notificationhub;

import com.example.notificationhub.application.NotificationDispatcher;
import com.example.notificationhub.interfaces.rest.NotificationController;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(NotificationController.class) // Se levanta únicamente la capa REST, aislando el contexto
class NotificationControllerIntegrationTest {
        
        @Autowired
        private MockMvc mockMvc;

        @MockBean
        private NotificationDispatcher dispatcher; // Mockeando el caso de uso/servicio

        @Test
        void testDispatchEndpoint() throws Exception {
                String jsonPayload = """
                {
                        "eventType": "USER_WELCOME",
                        "channels": ["slack", "email"],
                        "payload": {
                        "user_id": "12345",
                        "email": "dev@example.com",
                        "message": "Bienvenido a la plataforma"
                        }
                }
                """;

                mockMvc.perform(post("/v1/notifications/dispatch")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonPayload))
                        .andExpect(status().isOk())
                        .andExpect(jsonPath("$.status").value("success"))
                        .andExpect(jsonPath("$.dispatched_to[0]").value("slack"));

                // Verificamos que el controlador llamó correctamente al dispatcher
                Mockito.verify(dispatcher, Mockito.times(1))
                        .dispatch(Mockito.eq("USER_WELCOME"), Mockito.anyList(), Mockito.anyMap());
        }
}
