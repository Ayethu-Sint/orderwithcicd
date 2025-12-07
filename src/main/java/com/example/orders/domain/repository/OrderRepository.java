package com.example.orders.domain.repository;

import com.example.orders.domain.model.Order;
import java.util.List;

public interface OrderRepository {
    Order save(Order order);
    List<Order> findAll();
}
