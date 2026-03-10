package com.example.DispatchLoadBalancer.mapper;

import com.example.DispatchLoadBalancer.dto.VehicleDTO;
import com.example.DispatchLoadBalancer.entity.Vehicle;

public class VehicleMapper {

    public static Vehicle mapToEntity(VehicleDTO dto){

        Vehicle vehicle = new Vehicle();

        vehicle.setVehicleId(dto.getVehicleId());
        vehicle.setCapacity(dto.getCapacity());
        vehicle.setCurrentLatitude(dto.getCurrentLatitude());
        vehicle.setCurrentLongitude(dto.getCurrentLongitude());
        vehicle.setCurrentAddress(dto.getCurrentAddress());
        vehicle.setCurrentLoad(0);
        vehicle.setTotalDistance(0);

        return vehicle;
    }
}