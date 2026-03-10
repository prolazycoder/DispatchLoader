package com.example.DispatchLoadBalancer.service;

import com.example.DispatchLoadBalancer.dto.VehicleDTO;
import com.example.DispatchLoadBalancer.dto.VehicleRequestDTO;
import com.example.DispatchLoadBalancer.entity.Vehicle;
import com.example.DispatchLoadBalancer.mapper.VehicleMapper;
import com.example.DispatchLoadBalancer.repository.VehicleRepository;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Data
@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public void saveVehicles(VehicleRequestDTO request) {

        List<Vehicle> vehicles = new ArrayList<>();

        for (VehicleDTO dto : request.getVehicles()) {

            Vehicle vehicle = VehicleMapper.mapToEntity(dto);

            vehicles.add(vehicle);
        }

        vehicleRepository.saveAll(vehicles);
    }

    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }
}