package com.example.notificationhub;

import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.mongo.MongoAutoConfiguration;
import org.springframework.boot.autoconfigure.data.mongo.MongoDataAutoConfiguration;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@EnableAutoConfiguration(exclude = {
    DataSourceAutoConfiguration.class, 
    MongoAutoConfiguration.class, 
    MongoDataAutoConfiguration.class
})
class NotificationHubTests { // Aplica lo mismo para NotificationhubApplicationTests

    @Test
    void contextLoads() {
        // El contexto de Spring Boot ahora cargará con éxito sin buscar bases de datos
    }
}
