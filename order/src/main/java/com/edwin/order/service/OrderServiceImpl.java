package com.edwin.order.service;

import com.edwin.commons.dto.OrderFilter;
import com.edwin.commons.dto.OrderRequest;
import com.edwin.commons.dto.OrderResponse;
import com.edwin.commons.dto.PageResponse;
import com.edwin.commons.enums.OrderStatus;
import com.edwin.commons.exceptions.InvalidStatusTransitionException;
import com.edwin.commons.exceptions.OrderNotFoundException;
import com.edwin.order.entity.Order;
import com.edwin.order.mapper.OrderMapper;
import com.edwin.order.repository.OrderRepository;
import com.edwin.order.repository.OrderSpecifications;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Pageable;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository repository;
    private final OrderMapper mapper;

    @Override
    @Transactional
    public OrderResponse create(OrderRequest request) {
        Order saved = repository.save(mapper.requestAEntidad(request));
        log.info("Order created id={}", saved.getId());
        return mapper.entidadAResponse(saved);
    }

    @Override
    @Transactional
    public OrderResponse changeStatus(UUID id, OrderStatus newStatus) {
        Order order = getOrder(id);
        OrderStatus current = order.getStatus();

        if (!current.canTransitionTo(newStatus)) {
            throw new InvalidStatusTransitionException(current, newStatus);
        }

        order.setStatus(newStatus);
        // flush para que updatedAt y version estén actualizados al construir la respuesta
        Order saved = repository.saveAndFlush(order);
        log.info("Order status changed id={} from={} to={}", id, current, newStatus);
        return mapper.entidadAResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public OrderResponse findById(UUID id) {
        return mapper.entidadAResponse(getOrder(id));
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<OrderResponse> search(OrderFilter filter, Pageable pageable) {
        Instant from = filter.from() == null ? null
                : filter.from().atStartOfDay(ZoneOffset.UTC).toInstant();
        Instant toExclusive = filter.to() == null ? null
                : filter.to().plusDays(1).atStartOfDay(ZoneOffset.UTC).toInstant();

        Page<Order> page = repository.findAll(
                OrderSpecifications.withFilters(filter.status(), from, toExclusive,
                        filter.origin(), filter.destination()),
                pageable);
        return PageResponse.of(page.map(mapper::entidadAResponse));
    }

    private Order getOrder(UUID id) {
        return repository.findById(id).orElseThrow(() -> new OrderNotFoundException(id));
    }
}