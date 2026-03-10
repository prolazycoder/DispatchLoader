package com.example.DispatchLoadBalancer.controller;

import com.example.DispatchLoadBalancer.dto.OrderRequestDTO;
import com.example.DispatchLoadBalancer.service.OrderService;

import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/dispatch/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public Map<String, String> addOrders(@RequestBody OrderRequestDTO request) {

        orderService.saveOrders(request);

        return Map.of(
                "message", "Delivery orders accepted",
                "status", "success"
        );
    }
}