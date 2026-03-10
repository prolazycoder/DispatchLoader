package com.example.DispatchLoadBalancer.dto;

import lombok.Data;
import java.util.List;

@Data
public class DispatchPlanResponseDTO {
    private List<VehicleDispatchDTO> dispatchPlan;
}
