package com.edwin.driver.repository;

import com.edwin.driver.entity.Driver;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DriverRepository extends JpaRepository<Driver, UUID> {
    List<Driver> findByActiveTrue();
    boolean existsByLicenseNumber(String licenseNumber);
}