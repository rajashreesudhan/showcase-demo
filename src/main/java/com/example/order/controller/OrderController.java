package com.example.order.controller;

import com.example.order.model.Order;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final Map<String, Order> orders = new HashMap<>();

    @PostMapping
    public String createOrder(@RequestBody Order order) {
        order.setId(UUID.randomUUID().toString());
        orders.put(order.getId(), order);
        System.out.println("Order created: " + order.getItem());
        return "Created order " + order.getId();
    }

    @GetMapping("/{id}")
    public Order getOrder(@PathVariable String id) {
        System.out.println("Fetching order...");
        return orders.get(id);
    }
}
