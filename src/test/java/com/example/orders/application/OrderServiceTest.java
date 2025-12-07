package com.example.orders.application;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.assertEquals;

import com.example.orders.domain.events.OrderCreatedEvent;
import com.example.orders.domain.model.Order;
import com.example.orders.domain.repository.OrderRepository;
import com.example.orders.infrastructure.eventstore.OrderEventStore;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class OrderServiceTest {

    @Mock
    private OrderRepository orderRepo;

    @Mock
    private OrderEventStore eventStore;

    @InjectMocks
    private OrderService orderService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createOrder_savesOrderAndEmitsEvent() {
        Order mockSaved = new Order();
        mockSaved.setId(1L);
        mockSaved.setCustomerName("Bob");
        mockSaved.setTotalAmount(10.0);

        when(orderRepo.save(any(Order.class))).thenReturn(mockSaved);

        Order result = orderService.createOrder("Bob", 10.0);

        assertEquals(1L, result.getId());
        assertEquals("Bob", result.getCustomerName());
        verify(eventStore).save(any(OrderCreatedEvent.class));
    }
}
