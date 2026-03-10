package com.example.DispatchLoadBalancer.dto;

import lombok.Data;
import java.util.List;

@Data
public class VehicleDispatchDTO {

    private String vehicleId;
    private double totalLoad;
    private double totalDistance;
    private List<OrderDTO> assignedOrders;
}
