package com.appointmentbooking.models;

import java.math.BigDecimal;

/** A service offered by an admin, optionally with its provider's display name. */
public class Service {

    private int serviceId;
    private int adminId;
    private String serviceName;
    private String description;
    private BigDecimal price;
    private int durationMin;
    private boolean active = true;
    private String providerName;

    public Service() {
    }

    public Service(int adminId, String serviceName, String description,
                   BigDecimal price, int durationMin) {
        this.adminId = adminId;
        this.serviceName = serviceName;
        this.description = description;
        this.price = price;
        this.durationMin = durationMin;
    }

    public int getServiceId() {
        return serviceId;
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }

    public int getAdminId() {
        return adminId;
    }

    public void setAdminId(int adminId) {
        this.adminId = adminId;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public int getDurationMin() {
        return durationMin;
    }

    public void setDurationMin(int durationMin) {
        this.durationMin = durationMin;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public String getProviderName() {
        return providerName;
    }

    public void setProviderName(String providerName) {
        this.providerName = providerName;
    }

    @Override
    public String toString() {
        return serviceName;
    }
}
