package com.example.dashboard.model;

import java.util.HashMap;
import java.util.Map;

/**
 * Represents a service and its deployments across environments
 */
public class ServiceData {
    private String id;
    private String name;
    private String description;
    private Map<String, DeploymentData> deployments;

    public ServiceData() {
        this.deployments = new HashMap<>();
    }

    public ServiceData(String id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.deployments = new HashMap<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Map<String, DeploymentData> getDeployments() {
        return deployments;
    }

    public void setDeployments(Map<String, DeploymentData> deployments) {
        this.deployments = deployments;
    }

    public DeploymentData getDevelopment() {
        return deployments.get("development");
    }

    public DeploymentData getStaging() {
        return deployments.get("staging");
    }

    public DeploymentData getProduction() {
        return deployments.get("production");
    }
}
