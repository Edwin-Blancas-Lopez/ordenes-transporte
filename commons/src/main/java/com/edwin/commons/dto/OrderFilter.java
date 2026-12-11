package com.edwin.commons.dto;

import com.edwin.commons.enums.OrderStatus;

import java.time.LocalDate;

public record OrderFilter(
        OrderStatus status,
        LocalDate from,
        LocalDate to,
        String origin,
        String destination
) {}