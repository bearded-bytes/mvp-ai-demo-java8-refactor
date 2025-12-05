package com.example.dashboard.service;

import com.example.dashboard.model.DashboardData;
import com.example.dashboard.model.DeploymentData;
import com.example.dashboard.model.HealthStatus;
import com.example.dashboard.model.ServiceData;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Service for providing dashboard data
 * Currently uses mock data, but structured to easily swap in real API calls
 */
@Service
public class DashboardService {

    /**
     * Get dashboard data with all services and their deployment status
     */
    public DashboardData getDashboardData() {
        List<ServiceData> services = new ArrayList<>();

        // API Gateway
        ServiceData apiGateway = new ServiceData("api-gateway", "API Gateway",
                "Main API routing and rate limiting");
        apiGateway.getDeployments().put("development",
                new DeploymentData("v2.8.0", minutesAgo(30), "sarah.chen", HealthStatus.HEALTHY));
        apiGateway.getDeployments().put("staging",
                new DeploymentData("v2.7.1", daysAgo(1), "mike.johnson", HealthStatus.HEALTHY));
        apiGateway.getDeployments().put("production",
                new DeploymentData("v2.6.0", daysAgo(3), "sarah.chen", HealthStatus.HEALTHY));
        services.add(apiGateway);

        // Auth Service
        ServiceData authService = new ServiceData("auth-service", "Auth Service",
                "Authentication and authorization");
        authService.getDeployments().put("development",
                new DeploymentData("v3.2.1", hoursAgo(2), "alex.kumar", HealthStatus.HEALTHY));
        authService.getDeployments().put("staging",
                new DeploymentData("v3.2.0", daysAgo(2), "alex.kumar", HealthStatus.DEGRADED));
        authService.getDeployments().put("production",
                new DeploymentData("v3.1.0", daysAgo(7), "jordan.lee", HealthStatus.HEALTHY));
        services.add(authService);

        // User Service
        ServiceData userService = new ServiceData("user-service", "User Service",
                "User management and profiles");
        userService.getDeployments().put("development",
                new DeploymentData("v1.15.0", hoursAgo(1), "emily.watson", HealthStatus.HEALTHY));
        userService.getDeployments().put("staging",
                new DeploymentData("v1.14.2", hoursAgo(12), "emily.watson", HealthStatus.HEALTHY));
        userService.getDeployments().put("production",
                new DeploymentData("v1.14.0", daysAgo(5), "chris.martinez", HealthStatus.HEALTHY));
        services.add(userService);

        // Payment Service
        ServiceData paymentService = new ServiceData("payment-service", "Payment Service",
                "Payment processing and billing");
        paymentService.getDeployments().put("development",
                new DeploymentData("v4.1.0", hoursAgo(4), "david.park", HealthStatus.HEALTHY));
        paymentService.getDeployments().put("staging",
                new DeploymentData("v4.0.2", daysAgo(3), "david.park", HealthStatus.HEALTHY));
        paymentService.getDeployments().put("production",
                new DeploymentData("v3.9.1", daysAgo(10), "lisa.wong", HealthStatus.DOWN));
        services.add(paymentService);

        // Notification Service
        ServiceData notificationService = new ServiceData("notification-service", "Notification Service",
                "Email and SMS notifications");
        notificationService.getDeployments().put("development",
                new DeploymentData("v2.3.0", minutesAgo(15), "rachel.kim", HealthStatus.HEALTHY));
        notificationService.getDeployments().put("staging",
                new DeploymentData("v2.2.1", hoursAgo(36), "rachel.kim", HealthStatus.HEALTHY));
        notificationService.getDeployments().put("production",
                new DeploymentData("v2.2.0", daysAgo(4), "tom.anderson", HealthStatus.HEALTHY));
        services.add(notificationService);

        // Search Service
        ServiceData searchService = new ServiceData("search-service", "Search Service",
                "Full-text search and indexing");
        searchService.getDeployments().put("development",
                new DeploymentData("v5.0.0-beta", minutesAgo(30), "nina.patel", HealthStatus.DEGRADED));
        searchService.getDeployments().put("staging",
                new DeploymentData("v4.8.0", daysAgo(6), "nina.patel", HealthStatus.HEALTHY));
        searchService.getDeployments().put("production",
                new DeploymentData("v4.7.2", daysAgo(14), "james.taylor", HealthStatus.HEALTHY));
        services.add(searchService);

        return new DashboardData(services, new Date());
    }

    // Helper methods for creating timestamps
    private Date minutesAgo(int minutes) {
        return new Date(System.currentTimeMillis() - (minutes * 60 * 1000L));
    }

    private Date hoursAgo(int hours) {
        return new Date(System.currentTimeMillis() - (hours * 60 * 60 * 1000L));
    }

    private Date daysAgo(int days) {
        return new Date(System.currentTimeMillis() - (days * 24 * 60 * 60 * 1000L));
    }
}
