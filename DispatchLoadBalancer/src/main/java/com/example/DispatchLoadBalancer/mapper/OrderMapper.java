package com.example.DispatchLoadBalancer.mapper;

import com.example.DispatchLoadBalancer.dto.OrderDTO;
import com.example.DispatchLoadBalancer.entity.Order;

public class OrderMapper {

    public static Order mapToEntity(OrderDTO dto){

        Order order = new Order();

        order.setOrderId(dto.getOrderId());
        order.setLatitude(dto.getLatitude());
        order.setLongitude(dto.getLongitude());
        order.setAddress(dto.getAddress());
        order.setPackageWeight(dto.getPackageWeight());
        order.setPriority(dto.getPriority());
        order.setAssigned(false);

        return order;
    }
}