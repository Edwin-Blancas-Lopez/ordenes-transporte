package com.edwin.commons.dto;

import com.edwin.commons.enums.OrderStatus;

import java.time.Instant;
import java.util.UUID;

public record OrderResponse(
        UUID id,
        OrderStatus status,
        String origin,
        String destination,
        Instant createdAt,
        Instant updatedAt
) {}
