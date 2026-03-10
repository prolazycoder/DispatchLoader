package com.example.DispatchLoadBalancer.service;

import com.example.DispatchLoadBalancer.entity.*;
import com.example.DispatchLoadBalancer.repository.DispatchRepository;
import com.example.DispatchLoadBalancer.util.HaversineUtil;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class DispatchService {

    private final OrderService orderService;
    private final VehicleService vehicleService;

    public DispatchService(OrderService orderService,
                           VehicleService vehicleService) {

        this.orderService = orderService;
        this.vehicleService = vehicleService;
    }

    public Map<String,Object> generateDispatchPlan() {

        List<Order> orders = orderService.getAllOrders();
        List<Vehicle> vehicles = vehicleService.getAllVehicles();

        Map<String,Object> response = new HashMap<>();

        orders.sort(Comparator.comparingInt(o -> priorityValue(o.getPriority())));

        for (Order order : orders) {

            Vehicle bestVehicle = null;
            double minDistance = Double.MAX_VALUE;

            for (Vehicle vehicle : vehicles) {

                if (vehicle.getCurrentLoad() + order.getPackageWeight() > vehicle.getCapacity())
                    continue;

                double distance = HaversineUtil.calculateDistance(
                        vehicle.getCurrentLatitude(),
                        vehicle.getCurrentLongitude(),
                        order.getLatitude(),
                        order.getLongitude()
                );

                if (distance < minDistance) {
                    minDistance = distance;
                    bestVehicle = vehicle;
                }
            }

            if (bestVehicle != null) {

                bestVehicle.setCurrentLoad(
                        bestVehicle.getCurrentLoad() + order.getPackageWeight()
                );

                bestVehicle.setTotalDistance(
                        bestVehicle.getTotalDistance() + minDistance
                );

                order.setAssigned(true);
            }
        }

        response.put("vehicles", vehicles);
        response.put("orders", orders);

        return response;
    }
    private int priorityValue(String priority) {

        return switch (priority) {
            case "HIGH" -> 1;
            case "MEDIUM" -> 2;
            case "LOW" -> 3;
            default -> 4;
        };
    }
}