package com.example.DispatchLoadBalancer.service;

import com.example.DispatchLoadBalancer.dto.OrderDTO;
import com.example.DispatchLoadBalancer.dto.OrderRequestDTO;
import com.example.DispatchLoadBalancer.entity.Order;
import com.example.DispatchLoadBalancer.mapper.OrderMapper;
import com.example.DispatchLoadBalancer.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public void saveOrders(OrderRequestDTO request) {

        List<Order> orders = new ArrayList<>();

        for (OrderDTO dto : request.getOrders()) {

            Order order = OrderMapper.mapToEntity(dto);

            orders.add(order);
        }

        orderRepository.saveAll(orders);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}