package com.edwin.driver.service;

import com.edwin.commons.dto.DriverRequest;
import com.edwin.commons.dto.DriverResponse;
import com.edwin.commons.exceptions.DriverNotFoundException;
import com.edwin.commons.exceptions.DuplicateLicenseException;
import com.edwin.driver.entity.Driver;
import com.edwin.driver.mapper.DriverMapper;
import com.edwin.driver.repository.DriverRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class DriverServiceImpl implements DriverService {

    private final DriverRepository repository;
    private final DriverMapper mapper;

    @Override
    @Transactional
    public DriverResponse create(DriverRequest request) {
        if (repository.existsByLicenseNumber(request.licenseNumber())) {
            throw new DuplicateLicenseException(request.licenseNumber());
        }
        Driver saved = repository.save(mapper.requestAEntidad(request));
        log.info("Driver created id={}", saved.getId());
        return mapper.entidadAResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DriverResponse> findActive() {
        return mapper.toResponseList(repository.findByActiveTrue());
    }

    @Override
    @Transactional(readOnly = true)
    public DriverResponse findById(UUID id) {
        return repository.findById(id)
                .map(mapper::entidadAResponse)
                .orElseThrow(() ->
                        new DriverNotFoundException(
                                "No se encontró el conductor con ID: " + id
                        )
                );
    }
}