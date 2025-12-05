package com.example.dashboard.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Root data model for the dashboard
 */
public class DashboardData {
    private List<ServiceData> services;
    private Date updatedAt;

    public DashboardData() {
        this.services = new ArrayList<>();
        this.updatedAt = new Date();
    }

    public DashboardData(List<ServiceData> services, Date updatedAt) {
        this.services = services;
        this.updatedAt = updatedAt;
    }

    public List<ServiceData> getServices() {
        return services;
    }

    public void setServices(List<ServiceData> services) {
        this.services = services;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }
}
