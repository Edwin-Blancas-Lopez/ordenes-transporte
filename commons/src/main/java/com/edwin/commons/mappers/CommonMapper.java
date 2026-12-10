package com.edwin.commons.mappers;

import java.util.List;

public interface CommonMapper<RQ, RS, E> {

    E requestAEntidad(RQ request);

    RS entidadAResponse(E entidad);

    default List<RS> toResponseList(List<E> entities) {
        return entities.stream().map(this::entidadAResponse).toList();
    }
}