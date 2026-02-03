package com.example.dashboard.controller;

import com.example.dashboard.model.DashboardData;
import com.example.dashboard.model.DeploymentData;
import com.example.dashboard.model.ServiceData;
import com.example.dashboard.service.DashboardService;
import com.example.dashboard.util.DriftCalculator;
import com.example.dashboard.util.TimeFormatter;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controller for the main dashboard view
 * Modernized with Spring Boot 3 constructor injection and Java 21 features
 */
@Controller
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/")
    public String dashboard(Model model) {
        DashboardData dashboardData = dashboardService.getDashboardData();

        var serviceViewModels = dashboardData.services().stream()
                .map(ServiceViewModel::new)
                .toList();

        model.addAttribute("services", serviceViewModels);
        model.addAttribute("updatedAt", TimeFormatter.formatRelativeTime(dashboardData.updatedAt()));

        return "dashboard";
    }

    /**
     * View model for a service with calculated drift information
     * Using Java 21 record for immutability
     */
    public record ServiceViewModel(
        ServiceData service,
        DeploymentViewModel development,
        DeploymentViewModel staging,
        DeploymentViewModel production
    ) {
        public ServiceViewModel(ServiceData service) {
            this(
                service,
                createDeploymentViewModel(service.development(), false, service),
                createDeploymentViewModel(service.staging(), true, service),
                createDeploymentViewModel(service.production(), true, service)
            );
        }

        private static DeploymentViewModel createDeploymentViewModel(
                DeploymentData deployment,
                boolean checkDrift,
                ServiceData service) {
            if (!checkDrift || deployment == null) {
                return new DeploymentViewModel(deployment, false);
            }

            var devVersion = service.development() != null ? service.development().version() : null;
            var stgVersion = service.staging() != null ? service.staging().version() : null;
            var prodVersion = service.production() != null ? service.production().version() : null;

            var driftResult = DriftCalculator.shouldShowDriftWarning(devVersion, stgVersion, prodVersion);

            // Determine if this specific deployment has drift
            boolean hasDrift = (deployment == service.staging() && driftResult.stagingWarning())
                            || (deployment == service.production() && driftResult.prodWarning());

            return new DeploymentViewModel(deployment, hasDrift);
        }

        public ServiceData getService() {
            return service;
        }

        public DeploymentViewModel getDevelopment() {
            return development;
        }

        public DeploymentViewModel getStaging() {
            return staging;
        }

        public DeploymentViewModel getProduction() {
            return production;
        }
    }

    /**
     * View model for a deployment with formatted timestamps and drift info
     * Using Java 21 record for immutability
     */
    public record DeploymentViewModel(
        DeploymentData deployment,
        String relativeTime,
        boolean hasDrift
    ) {
        public DeploymentViewModel(DeploymentData deployment, boolean hasDrift) {
            this(
                deployment,
                deployment != null ? TimeFormatter.formatRelativeTime(deployment.deployedAt()) : "Unknown",
                hasDrift
            );
        }

        public DeploymentData getDeployment() {
            return deployment;
        }

        public String getRelativeTime() {
            return relativeTime;
        }

        public boolean isHasDrift() {
            return hasDrift;
        }
    }
}
