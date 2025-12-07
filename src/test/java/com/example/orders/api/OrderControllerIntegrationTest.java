package com.example.orders.api;

import com.example.orders.OrderServiceApplication;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.web.server.LocalServerPort;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(classes = OrderServiceApplication.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class OrderControllerIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void createAndListOrders() {
        String base = "http://localhost:" + port + "/api/orders";
        ResponseEntity<String> post = restTemplate.postForEntity(base + "?customer=IntTest&amount=5.5", null, String.class);
        assertThat(post.getStatusCode().is2xxSuccessful()).isTrue();

        ResponseEntity<String> get = restTemplate.getForEntity(base, String.class);
        assertThat(get.getStatusCode().is2xxSuccessful()).isTrue();
        assertThat(get.getBody()).contains("IntTest");
    }
}
