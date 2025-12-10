package com.example.RideShare.controller;



import com.example.RideShare.service.AnalyticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {

    @Autowired private AnalyticsService analyticsService;

    @GetMapping("/dashboard")
    public Map<String, Object> getDashboard() {
        return Map.of(
                "rideStatusCounts", analyticsService.getRideStats(),
                "totalRevenue", analyticsService.getTotalRevenue()
        );
    }
}
