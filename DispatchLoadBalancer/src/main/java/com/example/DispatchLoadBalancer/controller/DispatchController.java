package com.example.DispatchLoadBalancer.controller;

import com.example.DispatchLoadBalancer.service.DispatchService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/dispatch")
public class DispatchController {

    private final DispatchService dispatchService;

    public DispatchController(DispatchService dispatchService){
        this.dispatchService = dispatchService;
    }

        @GetMapping("/plan")
        public Map<String,Object> getPlan(){

            return dispatchService.generateDispatchPlan();
        }
    }