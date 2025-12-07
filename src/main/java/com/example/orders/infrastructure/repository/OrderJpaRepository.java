package com.example.orders.infrastructure.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.orders.domain.model.Order;

public interface OrderJpaRepository extends JpaRepository<Order, Long> {}
