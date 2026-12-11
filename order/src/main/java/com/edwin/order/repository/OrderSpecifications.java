package com.edwin.order.repository;

import com.edwin.commons.enums.OrderStatus;
import com.edwin.order.entity.Order;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class OrderSpecifications {

    private OrderSpecifications() {}

    public static Specification<Order> withFilters(OrderStatus status, Instant from, Instant toExclusive,
                                                   String origin, String destination) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (status != null) {
                predicates.add(cb.equal(root.get("status"), status));
            }
            if (from != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.<Instant>get("createdAt"), from));
            }
            if (toExclusive != null) {
                predicates.add(cb.lessThan(root.<Instant>get("createdAt"), toExclusive));
            }
            if (StringUtils.hasText(origin)) {
                predicates.add(cb.like(cb.lower(root.<String>get("origin")), contains(origin)));
            }
            if (StringUtils.hasText(destination)) {
                predicates.add(cb.like(cb.lower(root.<String>get("destination")), contains(destination)));
            }
            return cb.and(predicates.toArray(Predicate[]::new));
        };
    }

    private static String contains(String value) {
        return "%" + value.trim().toLowerCase(Locale.ROOT) + "%";
    }
}