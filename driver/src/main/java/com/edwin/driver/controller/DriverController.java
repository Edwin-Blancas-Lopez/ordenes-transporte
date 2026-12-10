package com.edwin.driver.controller;

import com.edwin.commons.dto.DriverRequest;
import com.edwin.commons.dto.DriverResponse;
import com.edwin.driver.service.DriverService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import java.util.UUID;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/drivers")
@RequiredArgsConstructor
@Tag(name = "Drivers")
public class DriverController {

    private final DriverService service;

    @PostMapping
    public ResponseEntity<DriverResponse> create(@Valid @RequestBody DriverRequest request) {
        DriverResponse created = service.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(created.id()).toUri();
        return ResponseEntity.created(location).body(created);
    }

    @GetMapping
    public List<DriverResponse> findActive() {
        return service.findActive();
    }

    @GetMapping("/{id}")
    public DriverResponse findById(@PathVariable UUID id) {
        return service.findById(id);
    }
}