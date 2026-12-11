package com.edwin.commons.dto;

import com.edwin.commons.enums.OrderStatus;
import jakarta.validation.constraints.NotNull;

public record StatusChangeRequest(@NotNull OrderStatus status) {}
