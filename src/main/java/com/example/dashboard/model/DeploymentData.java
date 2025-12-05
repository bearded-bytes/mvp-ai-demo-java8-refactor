package com.example.dashboard.model;

import java.util.Date;

/**
 * Represents deployment information for a service in a specific environment
 */
public class DeploymentData {
    private String version;
    private Date deployedAt;
    private String deployedBy;
    private HealthStatus health;

    public DeploymentData() {
    }

    public DeploymentData(String version, Date deployedAt, String deployedBy, HealthStatus health) {
        this.version = version;
        this.deployedAt = deployedAt;
        this.deployedBy = deployedBy;
        this.health = health;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public Date getDeployedAt() {
        return deployedAt;
    }

    public void setDeployedAt(Date deployedAt) {
        this.deployedAt = deployedAt;
    }

    public String getDeployedBy() {
        return deployedBy;
    }

    public void setDeployedBy(String deployedBy) {
        this.deployedBy = deployedBy;
    }

    public HealthStatus getHealth() {
        return health;
    }

    public void setHealth(HealthStatus health) {
        this.health = health;
    }
}
