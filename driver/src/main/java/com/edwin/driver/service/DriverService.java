package com.edwin.driver.service;

import com.edwin.commons.dto.DriverRequest;
import com.edwin.commons.dto.DriverResponse;
import java.util.UUID;

import java.util.List;

public interface DriverService {
    DriverResponse create(DriverRequest request);
    List<DriverResponse> findActive();
    DriverResponse findById(UUID id);
}