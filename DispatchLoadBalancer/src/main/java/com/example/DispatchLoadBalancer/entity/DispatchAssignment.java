package com.example.DispatchLoadBalancer.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="dispatch_assignments")
public class DispatchAssignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Vehicle vehicle;

    @ManyToOne
    private Order order;

    private double distance;
}