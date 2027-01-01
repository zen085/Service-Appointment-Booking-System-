
-- =====================================================
-- SERVICE APPOINTMENT BOOKING SYSTEM
-- Database Schema
-- PostgreSQL 14+
-- =====================================================

-- =====================================================
-- 1. USERS
-- Stores customers and service providers
-- =====================================================

CREATE TABLE users(
    user_id         SERIAL PRIMARY KEY,
    full_name       VARCHAR(100) NOT NULL,
    email           VARCHAR(100) NOT NULL UNIQUE,
    password_hash   VARCHAR(255) NOT NULL,
    phone           VARCHAR(12),
    role            VARCHAR(25) NOT NULL
                    CHECK(role IN ('CUSTOMER','ADMIN')),
    business_name   VARCHAR(120),
    created_at      TIMESTAMP DEFAULT CURRENT_TIMESTAMP 
);


-- =====================================================
-- 2. SERVICES
-- Stores services offered by admins
-- =====================================================

CREATE TABLE services(
    service_id          SERIAL PRIMARY KEY,
    admin_id            INT NOT NULL
                        REFERENCES users(user_id) ON DELETE CASCADE,
    service_name        VARCHAR(120) NOT NULL,
    description         TEXT,
    price               NUMERIC(10,2) NOT NULL CHECK(price >= 0),
    duration_min        INT NOT NULL CHECK (duration_min > 0),
    image_url           VARCHAR(500),
    is_active           BOOLEAN NOT NULL DEFAULT TRUE,
    created_at          TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- =====================================================
-- 3. AVAILABILITY
-- Stores recurring weekly working hours
-- =====================================================

CREATE TABLE availability(
    availability_id         SERIAL PRIMARY KEY,
    service_id              INT NOT NULL
                            REFERENCES services(service_id) ON DELETE CASCADE,
    day_of_week             INT NOT NULL
                            CHECK(day_of_week BETWEEN 1 AND 7),
    start_time              TIME NOT NULL,
    end_time                TIME NOT NULL,
    is_active               BOOLEAN NOT NULL DEFAULT TRUE,
    
    CHECK( end_time > start_time),
    UNIQUE(service_id, day_of_week)
);


-- =====================================================
-- 4. BLOCKED SLOTS
-- Stores dates and times when services are unavailable
-- =====================================================

CREATE TABLE blocked_slots(
    block_id                SERIAL PRIMARY KEY,
    service_id              INT NOT NULL
                            REFERENCES services(service_id) ON DELETE CASCADE,
    blocked_date            DATE NOT NULL,
    start_time              TIME NOT NULL,
    end_time                TIME NOT NULL,
    reason                  VARCHAR(200),

    CHECK(end_time > start_time)
);

-- =====================================================
-- 5. APPOINTMENTS
-- Stores customer appointment requests
-- =====================================================

CREATE TABLE appointments(
    appointment_id          SERIAL PRIMARY KEY,
    customer_id             INT NOT NULL
                            REFERENCES users(user_id) ON DELETE CASCADE,
    service_id              INT NOT NULL
                            REFERENCES services(service_id) ON DELETE CASCADE,
    appt_date               DATE NOT NULL,
    start_time              TIME NOT NULL,
    end_time                TIME NOT NULL,
    status                  VARCHAR(20) NOT NULL DEFAULT 'PENDIND'
                            CHECK(
                                status IN(
                                    'PENDING',
                                    'APPROVED',
                                    'REJECTED',
                                    'CANCELLED'
                                )
                            ),
    notes                   TEXT,
    created_at              TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CHECK(end_time > start_time)
);

-- =====================================================
-- 6. INDEXES
-- Improve query performance and prevent duplicate bookings
-- =====================================================

CREATE UNIQUE INDEX indx_unique_active_booking
ON appointments(service_id,appt_date,start_time)
WHERE status IN ('PENDING','APPROVED')