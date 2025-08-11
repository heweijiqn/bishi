package com.example.demo.controller;

import com.example.demo.model.Order;
import com.example.demo.service.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/stats")
public class StatsController {

    @Autowired
    private Service service;

    public StatsController(Service service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<?> getStatistics() {
        List<Order> orders = service.listOrders();
        long totalOrders = orders.size();
        double totalRevenue = orders.stream()
                .mapToDouble(Order::getPrice)
                .sum();
        totalRevenue = Math.round(totalRevenue * 100.0) / 100.0;

        Map<String, Long> statusCounts = orders.stream()
                .collect(Collectors.groupingBy(Order::getStatus, Collectors.counting()));

        Map<String, Object> stats = new HashMap<>();
        stats.put("totalOrders", totalOrders);
        stats.put("totalRevenue", totalRevenue);
        stats.put("statusCounts", statusCounts);

        return ResponseEntity.ok(stats);
    }
}
