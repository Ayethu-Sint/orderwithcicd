package com.example.orders.application;

import com.example.orders.domain.model.Order;
import com.example.orders.domain.repository.OrderRepository;
import com.example.orders.domain.events.OrderCreatedEvent;
import com.example.orders.infrastructure.eventstore.OrderEventStore;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepo;
    private final OrderEventStore eventStore;

    public OrderService(OrderRepository orderRepo, OrderEventStore eventStore) {
        this.orderRepo = orderRepo;
        this.eventStore = eventStore;
    }

    public Order createOrder(String customer, Double amount) {
        Order order = new Order();
        order.setCustomerName(customer);
        order.setTotalAmount(amount);

        Order saved = orderRepo.save(order);

        // Log to MongoDB
        eventStore.save(new OrderCreatedEvent(saved.getId(), customer, amount));

        return saved;
    }

    public List<Order> listOrders() {
        return orderRepo.findAll();
    }
}
