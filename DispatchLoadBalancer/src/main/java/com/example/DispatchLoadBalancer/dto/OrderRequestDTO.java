package com.example.DispatchLoadBalancer.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Data
@Getter
@Setter
public class OrderRequestDTO {

    private List<OrderDTO> orders;
}
