package com.example.DispatchLoadBalancer.controller;

import com.example.DispatchLoadBalancer.dto.VehicleRequestDTO;
import com.example.DispatchLoadBalancer.service.VehicleService;

import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/dispatch/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService){
        this.vehicleService = vehicleService;
    }

    @PostMapping
    public Map<String,String> addVehicles(@RequestBody VehicleRequestDTO request){

        vehicleService.saveVehicles(request);

        return Map.of(
                "message","Vehicle details accepted",
                "status","success"
        );
    }
}