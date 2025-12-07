package com.example.orders.api;

import com.example.orders.application.OrderService;
import com.example.orders.domain.model.Order;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public Order create(@RequestParam String customer, @RequestParam Double amount) {
        return orderService.createOrder(customer, amount);
    }

    @GetMapping
    public List<Order> list() {
        return orderService.listOrders();
    }
}
