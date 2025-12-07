package com.example.orders.infrastructure.eventstore;

import com.example.orders.domain.events.OrderCreatedEvent;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderEventStore extends MongoRepository<OrderCreatedEvent, String> {}
