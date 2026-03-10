package com.example.DispatchLoadBalancer.entity;

import jakarta.persistence.*;
import lombok.Data;
//import com.example.DispatchLoadBalancer.entity.DispatchAssignment;
import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name="vehicles")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String vehicleId;

    private double capacity;

    private double currentLatitude;
    private double currentLongitude;

    private String currentAddress;

    private double currentLoad = 0;

    private double totalDistance = 0;

    @OneToMany(mappedBy = "vehicle", cascade = CascadeType.ALL)
    private List<DispatchAssignment> assignments = new ArrayList<>();
}