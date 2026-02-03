package com.example.dashboard.model;

import java.util.HashMap;
import java.util.Map;

/**
 * Represents a service and its deployments across environments
 * Uses traditional class due to mutable deployments map
 */
public class ServiceData {
    private final String id;
    private final String name;
    private final String description;
    private final Map<String, DeploymentData> deployments;

    public ServiceData(String id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.deployments = new HashMap<>();
    }

    public String id() {
        return id;
    }

    public String name() {
        return name;
    }

    public String description() {
        return description;
    }

    public Map<String, DeploymentData> getDeployments() {
        return deployments;
    }

    public DeploymentData development() {
        return deployments.get("development");
    }

    public DeploymentData staging() {
        return deployments.get("staging");
    }

    public DeploymentData production() {
        return deployments.get("production");
    }
}
