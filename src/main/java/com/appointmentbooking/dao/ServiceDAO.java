package com.appointmentbooking.dao;

import com.appointmentbooking.config.DatabaseConnection;
import com.appointmentbooking.models.Service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/** Blocking database access for services; do not call on the Swing EDT. */
public class ServiceDAO {

    @FunctionalInterface
    public interface ConnectionProvider {
        Connection getConnection() throws SQLException;
    }

    private static final BigDecimal MAX_PRICE = new BigDecimal("99999999.99");

    private static final String SELECT_SERVICE = """
            SELECT s.service_id, s.admin_id, s.service_name, s.description,
                   s.price, s.duration_min, s.is_active,
                   COALESCE(NULLIF(TRIM(u.business_name), ''), u.full_name) AS provider_name
            FROM services s
            JOIN users u ON u.user_id = s.admin_id
            """;

    private final ConnectionProvider connections;

    public ServiceDAO() {
        this(DatabaseConnection::getConnection);
    }

    public ServiceDAO(ConnectionProvider connections) {
        this.connections = Objects.requireNonNull(connections);
    }

    public List<Service> getAllActiveServices() throws SQLException {
        String sql = SELECT_SERVICE
                + "WHERE s.is_active = TRUE ORDER BY s.service_name, s.service_id";
        try (Connection connection = connections.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            return readAll(statement);
        }
    }

    public Optional<Service> getActiveServiceById(int serviceId) throws SQLException {
        String sql = SELECT_SERVICE + "WHERE s.service_id = ? AND s.is_active = TRUE";
        try (Connection connection = connections.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, serviceId);
            return readAll(statement).stream().findFirst();
        }
    }

    /** Includes inactive services; pass the logged-in admin's ID. */
    public List<Service> getServicesByAdmin(int adminId) throws SQLException {
        String sql = SELECT_SERVICE
                + "WHERE s.admin_id = ? ORDER BY s.service_name, s.service_id";
        try (Connection connection = connections.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, adminId);
            return readAll(statement);
        }
    }

    /** Returns the generated service ID and rejects owners who are not admins. */
    public int addService(Service service) throws SQLException {
        validate(service);
        String sql = """
                INSERT INTO services
                    (admin_id, service_name, description, price, duration_min, is_active)
                SELECT user_id, ?, ?, ?, ?, ?
                FROM users
                WHERE user_id = ? AND role = 'ADMIN'
                RETURNING service_id
                """;
        try (Connection connection = connections.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, service.getServiceName().trim());
            statement.setString(2, service.getDescription());
            statement.setBigDecimal(3, service.getPrice());
            statement.setInt(4, service.getDurationMin());
            statement.setBoolean(5, service.isActive());
            statement.setInt(6, service.getAdminId());
            try (ResultSet result = statement.executeQuery()) {
                if (!result.next()) {
                    throw new SQLException("Service not added: owner is not an admin.");
                }
                int serviceId = result.getInt("service_id");
                service.setServiceId(serviceId);
                return serviceId;
            }
        }
    }

    /** Updates service details without changing its owner or active state. */
    public boolean updateService(Service service) throws SQLException {
        validate(service);
        String sql = """
                UPDATE services
                SET service_name = ?, description = ?, price = ?, duration_min = ?
                WHERE service_id = ? AND admin_id = ?
                """;
        try (Connection connection = connections.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, service.getServiceName().trim());
            statement.setString(2, service.getDescription());
            statement.setBigDecimal(3, service.getPrice());
            statement.setInt(4, service.getDurationMin());
            statement.setInt(5, service.getServiceId());
            statement.setInt(6, service.getAdminId());
            return statement.executeUpdate() == 1;
        }
    }

    public boolean deactivateService(int serviceId, int adminId) throws SQLException {
        String sql = """
                UPDATE services
                SET is_active = FALSE
                WHERE service_id = ? AND admin_id = ?
                """;
        try (Connection connection = connections.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, serviceId);
            statement.setInt(2, adminId);
            return statement.executeUpdate() == 1;
        }
    }

    private static List<Service> readAll(PreparedStatement statement) throws SQLException {
        try (ResultSet result = statement.executeQuery()) {
            List<Service> services = new ArrayList<>();
            while (result.next()) {
                services.add(map(result));
            }
            return services;
        }
    }

    private static Service map(ResultSet result) throws SQLException {
        Service service = new Service(
                result.getInt("admin_id"),
                result.getString("service_name"),
                result.getString("description"),
                result.getBigDecimal("price"),
                result.getInt("duration_min"));
        service.setServiceId(result.getInt("service_id"));
        service.setActive(result.getBoolean("is_active"));
        service.setProviderName(result.getString("provider_name"));
        return service;
    }

    private static void validate(Service service) {
        Objects.requireNonNull(service, "service");
        String name = service.getServiceName();
        if (name == null || name.isBlank() || name.trim().length() > 120) {
            throw new IllegalArgumentException("Service name must be 1 to 120 characters.");
        }
        BigDecimal price = service.getPrice();
        if (price == null || price.signum() < 0 || price.compareTo(MAX_PRICE) > 0
                || price.stripTrailingZeros().scale() > 2) {
            throw new IllegalArgumentException(
                    "Price must be 0 to 99999999.99 with at most 2 decimals.");
        }
        if (service.getDurationMin() <= 0) {
            throw new IllegalArgumentException("Duration must be greater than zero.");
        }
    }
}
