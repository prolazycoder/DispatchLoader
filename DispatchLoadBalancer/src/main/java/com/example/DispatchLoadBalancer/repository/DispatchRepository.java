package com.example.DispatchLoadBalancer.repository;

import org.springframework.data.jpa.repository.JpaRepository;

public interface DispatchRepository extends JpaRepository<com.example.DispatchLoadBalancer.entity.DispatchAssignment, Long> {
}