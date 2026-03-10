package com.example.DispatchLoadBalancer.service;

import com.example.DispatchLoadBalancer.dto.DispatchPlanResponseDTO;
import com.example.DispatchLoadBalancer.dto.OrderDTO;
import com.example.DispatchLoadBalancer.dto.VehicleDispatchDTO;
import com.example.DispatchLoadBalancer.entity.*;
import com.example.DispatchLoadBalancer.repository.DispatchRepository;
import com.example.DispatchLoadBalancer.repository.OrderRepository;
import com.example.DispatchLoadBalancer.repository.VehicleRepository;
import com.example.DispatchLoadBalancer.util.HaversineUtil;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class DispatchService {

    private final OrderService orderService;
    private final VehicleService vehicleService;
    private final VehicleRepository vehicleRepository;
    private final OrderRepository orderRepository;
    private final DispatchRepository dispatchAssignmentRepository;

    public DispatchService(OrderService orderService,VehicleService vehicleService,VehicleRepository vehicleRepository,
                           OrderRepository orderRepository,DispatchRepository dispatchAssignmentRepository) {

        this.orderService = orderService;
        this.vehicleService = vehicleService;
        this.vehicleRepository = vehicleRepository;
        this.orderRepository = orderRepository;
        this.dispatchAssignmentRepository = dispatchAssignmentRepository;
    }

    public DispatchPlanResponseDTO generateDispatchPlan() {

        List<Order> orders = orderService.getAllOrders();
        List<Vehicle> vehicles = vehicleService.getAllVehicles();

        orders.sort(Comparator.comparingInt(o -> priorityValue(o.getPriority())));

        Map<String, List<OrderDTO>> vehicleAssignments = new HashMap<>();

        for (Vehicle vehicle : vehicles) {
            vehicleAssignments.put(vehicle.getVehicleId(), new ArrayList<>());
        }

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

                vehicleRepository.save(bestVehicle);

                order.setAssigned(true);
                orderRepository.save(order);

                DispatchAssignment assignment = new DispatchAssignment();
                assignment.setVehicle(bestVehicle);
                assignment.setOrder(order);
                assignment.setDistance(minDistance);

                dispatchAssignmentRepository.save(assignment);

                OrderDTO dto = new OrderDTO();
                dto.setOrderId(order.getOrderId());
                dto.setAddress(order.getAddress());
                dto.setLatitude(order.getLatitude());
                dto.setLongitude(order.getLongitude());
                dto.setPackageWeight(order.getPackageWeight());
                dto.setPriority(order.getPriority());

                vehicleAssignments.get(bestVehicle.getVehicleId()).add(dto);
            }
        }

        List<VehicleDispatchDTO> dispatchPlan = new ArrayList<>();

        for (Vehicle vehicle : vehicles) {

            List<OrderDTO> assignedOrders = vehicleAssignments.get(vehicle.getVehicleId());

            if (!assignedOrders.isEmpty()) {

                VehicleDispatchDTO dto = new VehicleDispatchDTO();

                dto.setVehicleId(vehicle.getVehicleId());
                dto.setTotalLoad(vehicle.getCurrentLoad());
                dto.setTotalDistance(vehicle.getTotalDistance());
                dto.setAssignedOrders(assignedOrders);

                dispatchPlan.add(dto);
            }
        }

        DispatchPlanResponseDTO response = new DispatchPlanResponseDTO();
        response.setDispatchPlan(dispatchPlan);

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