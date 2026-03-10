package com.example.DispatchLoadBalancer.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String orderId;
    private double latitude;
    private double longitude;
    private String address;
    private double packageWeight;
    private String priority;

    private boolean assigned = false;
}