package com.edwin.commons.exceptions;

import com.edwin.commons.enums.OrderStatus;

public class InvalidStatusTransitionException extends RuntimeException {
    public InvalidStatusTransitionException(OrderStatus from, OrderStatus to) {
        super("Cannot change order status from %s to %s".formatted(from, to));
    }
}
