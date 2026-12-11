package com.edwin.order.mapper;

import com.edwin.commons.dto.OrderRequest;
import com.edwin.commons.dto.OrderResponse;
import com.edwin.commons.mappers.CommonMapper;
import com.edwin.order.entity.Order;
import org.springframework.stereotype.Component;

@Component
public class OrderMapper implements CommonMapper<OrderRequest, OrderResponse, Order> {

    @Override
    public Order requestAEntidad(OrderRequest request) {
        if (request == null) return null;

        return Order.builder()
                .origin(request.origin())
                .destination(request.destination())
                .build();
    }

    @Override
    public OrderResponse entidadAResponse(Order entidad) {
        if (entidad == null) return null;

        return new OrderResponse(
                entidad.getId(),
                entidad.getStatus(),
                entidad.getOrigin(),
                entidad.getDestination(),
                entidad.getCreatedAt(),
                entidad.getUpdatedAt());
    }
}
