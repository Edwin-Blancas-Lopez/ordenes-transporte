package com.edwin.commons.enums;

import java.util.Map;
import java.util.Set;

public enum OrderStatus {
    CREATED, IN_TRANSIT, DELIVERED, CANCELLED;

    private static final Map<OrderStatus, Set<OrderStatus>> ALLOWED = Map.of(
            CREATED,    Set.of(IN_TRANSIT, CANCELLED),
            IN_TRANSIT, Set.of(DELIVERED, CANCELLED),
            DELIVERED,  Set.of(),
            CANCELLED,  Set.of()
    );

    public boolean canTransitionTo(OrderStatus target) {
        return ALLOWED.get(this).contains(target);
    }
}