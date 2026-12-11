package com.edwin.order.service;

import com.edwin.commons.dto.OrderFilter;
import com.edwin.commons.dto.OrderRequest;
import com.edwin.commons.dto.OrderResponse;
import com.edwin.commons.dto.PageResponse;
import com.edwin.commons.enums.OrderStatus;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface OrderService {
    OrderResponse create(OrderRequest request);
    OrderResponse changeStatus(UUID id, OrderStatus newStatus);
    OrderResponse findById(UUID id);
    PageResponse<OrderResponse> search(OrderFilter filter, Pageable pageable);
}
