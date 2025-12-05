package com.example.dashboard.controller;

import com.example.dashboard.model.DashboardData;
import com.example.dashboard.model.DeploymentData;
import com.example.dashboard.model.ServiceData;
import com.example.dashboard.service.DashboardService;
import com.example.dashboard.util.DriftCalculator;
import com.example.dashboard.util.TimeFormatter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

/**
 * Controller for the main dashboard view
 */
@Controller
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    @GetMapping("/")
    public String dashboard(Model model) {
        DashboardData dashboardData = dashboardService.getDashboardData();

        // Prepare view models with calculated fields
        List<ServiceViewModel> serviceViewModels = new ArrayList<>();

        for (ServiceData service : dashboardData.getServices()) {
            ServiceViewModel viewModel = new ServiceViewModel(service);
            serviceViewModels.add(viewModel);
        }

        model.addAttribute("services", serviceViewModels);
        model.addAttribute("updatedAt", TimeFormatter.formatRelativeTime(dashboardData.getUpdatedAt()));

        return "dashboard";
    }

    /**
     * View model for a service with calculated drift information
     */
    public static class ServiceViewModel {
        private final ServiceData service;
        private final DeploymentViewModel development;
        private final DeploymentViewModel staging;
        private final DeploymentViewModel production;

        public ServiceViewModel(ServiceData service) {
            this.service = service;

            DeploymentData dev = service.getDevelopment();
            DeploymentData stg = service.getStaging();
            DeploymentData prod = service.getProduction();

            // Calculate drift
            String devVersion = dev != null ? dev.getVersion() : null;
            String stgVersion = stg != null ? stg.getVersion() : null;
            String prodVersion = prod != null ? prod.getVersion() : null;

            DriftCalculator.DriftResult driftResult =
                DriftCalculator.shouldShowDriftWarning(devVersion, stgVersion, prodVersion);

            this.development = new DeploymentViewModel(dev, false);
            this.staging = new DeploymentViewModel(stg, driftResult.stagingWarning);
            this.production = new DeploymentViewModel(prod, driftResult.prodWarning);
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
     */
    public static class DeploymentViewModel {
        private final DeploymentData deployment;
        private final String relativeTime;
        private final boolean hasDrift;

        public DeploymentViewModel(DeploymentData deployment, boolean hasDrift) {
            this.deployment = deployment;
            this.hasDrift = hasDrift;
            this.relativeTime = deployment != null ?
                TimeFormatter.formatRelativeTime(deployment.getDeployedAt()) : "Unknown";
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
