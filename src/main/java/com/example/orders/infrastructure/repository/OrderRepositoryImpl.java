package com.example.orders.infrastructure.repository;

import java.util.List;
import org.springframework.stereotype.Repository;
import com.example.orders.domain.model.Order;
import com.example.orders.domain.repository.OrderRepository;

@Repository
public class OrderRepositoryImpl implements OrderRepository {

    private final OrderJpaRepository jpaRepo;

    public OrderRepositoryImpl(OrderJpaRepository jpaRepo) {
        this.jpaRepo = jpaRepo;
    }

    @Override
    public Order save(Order order) {
        return jpaRepo.save(order);
    }

    @Override
    public List<Order> findAll() {
        return jpaRepo.findAll();
    }
}
