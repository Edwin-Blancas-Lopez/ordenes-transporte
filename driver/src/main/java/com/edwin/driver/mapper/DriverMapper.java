package com.edwin.driver.mapper;
import com.edwin.commons.dto.DriverRequest;
import com.edwin.commons.dto.DriverResponse;
import com.edwin.commons.mappers.CommonMapper;
import com.edwin.driver.entity.Driver;
import org.springframework.stereotype.Component;

@Component
public class DriverMapper implements CommonMapper<DriverRequest, DriverResponse, Driver> {

    @Override
    public Driver requestAEntidad(DriverRequest request) {
        if (request == null) return null;

        Driver.DriverBuilder builder = Driver.builder()
                .name(request.name())
                .licenseNumber(request.licenseNumber());

        if (request.active() != null) {
            builder.active(request.active());
        }
        return builder.build();
    }

    @Override
    public DriverResponse entidadAResponse(Driver entidad) {
        if (entidad == null) return null;

        return new DriverResponse(
                entidad.getId(),
                entidad.getName(),
                entidad.getLicenseNumber(),
                entidad.isActive());
    }
}