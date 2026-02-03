package com.example.dashboard.service;

import com.example.dashboard.model.DashboardData;
import com.example.dashboard.model.DeploymentData;
import com.example.dashboard.model.HealthStatus;
import com.example.dashboard.model.ServiceData;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.List;

/**
 * Service for providing dashboard data
 * Currently uses mock data, but structured to easily swap in real API calls
 * Modernized with Java 21 features
 */
@Service
public class DashboardService {

    /**
     * Get dashboard data with all services and their deployment status
     */
    public DashboardData getDashboardData() {
        var services = List.of(
            createApiGateway(),
            createAuthService(),
            createUserService(),
            createPaymentService(),
            createNotificationService(),
            createSearchService()
        );

        return new DashboardData(services, Instant.now());
    }

    private ServiceData createApiGateway() {
        var service = new ServiceData("api-gateway", "API Gateway",
                "Main API routing and rate limiting");
        service.getDeployments().put("development",
                new DeploymentData("v2.8.0", minutesAgo(30), "sarah.chen", HealthStatus.HEALTHY));
        service.getDeployments().put("staging",
                new DeploymentData("v2.7.1", daysAgo(1), "mike.johnson", HealthStatus.HEALTHY));
        service.getDeployments().put("production",
                new DeploymentData("v2.6.0", daysAgo(3), "sarah.chen", HealthStatus.HEALTHY));
        return service;
    }

    private ServiceData createAuthService() {
        var service = new ServiceData("auth-service", "Auth Service",
                "Authentication and authorization");
        service.getDeployments().put("development",
                new DeploymentData("v3.2.1", hoursAgo(2), "alex.kumar", HealthStatus.HEALTHY));
        service.getDeployments().put("staging",
                new DeploymentData("v3.2.0", daysAgo(2), "alex.kumar", HealthStatus.DEGRADED));
        service.getDeployments().put("production",
                new DeploymentData("v3.1.0", daysAgo(7), "jordan.lee", HealthStatus.HEALTHY));
        return service;
    }

    private ServiceData createUserService() {
        var service = new ServiceData("user-service", "User Service",
                "User management and profiles");
        service.getDeployments().put("development",
                new DeploymentData("v1.15.0", hoursAgo(1), "emily.watson", HealthStatus.HEALTHY));
        service.getDeployments().put("staging",
                new DeploymentData("v1.14.2", hoursAgo(12), "emily.watson", HealthStatus.HEALTHY));
        service.getDeployments().put("production",
                new DeploymentData("v1.14.0", daysAgo(5), "chris.martinez", HealthStatus.HEALTHY));
        return service;
    }

    private ServiceData createPaymentService() {
        var service = new ServiceData("payment-service", "Payment Service",
                "Payment processing and billing");
        service.getDeployments().put("development",
                new DeploymentData("v4.1.0", hoursAgo(4), "david.park", HealthStatus.HEALTHY));
        service.getDeployments().put("staging",
                new DeploymentData("v4.0.2", daysAgo(3), "david.park", HealthStatus.HEALTHY));
        service.getDeployments().put("production",
                new DeploymentData("v3.9.1", daysAgo(10), "lisa.wong", HealthStatus.DOWN));
        return service;
    }

    private ServiceData createNotificationService() {
        var service = new ServiceData("notification-service", "Notification Service",
                "Email and SMS notifications");
        service.getDeployments().put("development",
                new DeploymentData("v2.3.0", minutesAgo(15), "rachel.kim", HealthStatus.HEALTHY));
        service.getDeployments().put("staging",
                new DeploymentData("v2.2.1", hoursAgo(36), "rachel.kim", HealthStatus.HEALTHY));
        service.getDeployments().put("production",
                new DeploymentData("v2.2.0", daysAgo(4), "tom.anderson", HealthStatus.HEALTHY));
        return service;
    }

    private ServiceData createSearchService() {
        var service = new ServiceData("search-service", "Search Service",
                "Full-text search and indexing");
        service.getDeployments().put("development",
                new DeploymentData("v5.0.0-beta", minutesAgo(30), "nina.patel", HealthStatus.DEGRADED));
        service.getDeployments().put("staging",
                new DeploymentData("v4.8.0", daysAgo(6), "nina.patel", HealthStatus.HEALTHY));
        service.getDeployments().put("production",
                new DeploymentData("v4.7.2", daysAgo(14), "james.taylor", HealthStatus.HEALTHY));
        return service;
    }

    // Helper methods for creating timestamps using java.time API
    private Instant minutesAgo(int minutes) {
        return Instant.now().minus(Duration.ofMinutes(minutes));
    }

    private Instant hoursAgo(int hours) {
        return Instant.now().minus(Duration.ofHours(hours));
    }

    private Instant daysAgo(int days) {
        return Instant.now().minus(Duration.ofDays(days));
    }
}
