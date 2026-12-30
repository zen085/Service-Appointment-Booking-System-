
package controllers;

import dao.ServiceDAO;
import models.Service;

import java.util.List;

public class AdminCatalogController {

    private final int adminId;
    private final ServiceDAO serviceDAO;

    public AdminCatalogController(int adminId) {

        if (adminId <= 0) {
            throw new IllegalArgumentException(
                "Invalid administrator ID"
            );
        }

        this.adminId = adminId;
        this.serviceDAO = new ServiceDAO();
    }

    public List<Service> getMyServices() {
        return serviceDAO.getServicesByAdmin(adminId);
    }

    public boolean addService(Service service) {

        if (service == null ||
            service.getServiceName() == null ||
            service.getServiceName().trim().isEmpty()) {

            throw new IllegalArgumentException(
                "Service name is required"
            );
        }

        if (service.getPrice() < 0 ||
            service.getDurationMin() <= 0) {

            throw new IllegalArgumentException(
                "Invalid price or duration"
            );
        }

        return serviceDAO.addService(service, adminId);
    }

    public boolean updateService(Service service) {

        if (service == null) {
            throw new IllegalArgumentException(
                "Select a service"
            );
        }

        return serviceDAO.updateService(service, adminId);
    }

    public boolean deleteService(int serviceId) {

        if (serviceId <= 0) {
            throw new IllegalArgumentException(
                "Invalid service ID"
            );
        }

        return serviceDAO.deleteService(serviceId, adminId);
    }

    public boolean changeServiceStatus(
            int serviceId, boolean active) {

        return serviceDAO.changeServiceStatus(
            serviceId, adminId, active
        );
    }
}
