package ua.kpi.comsys.dop;

import java.math.BigDecimal;
import java.time.LocalDate;

public sealed interface OrderStatus
        permits OrderStatus.Pending, OrderStatus.Paid, OrderStatus.Shipped, OrderStatus.Cancelled {

    record Pending() implements OrderStatus {
    }

    record Paid(String paymentId, BigDecimal amount) implements OrderStatus {
        public Paid {
            if (paymentId == null || paymentId.isBlank()) {
                throw new IllegalArgumentException("Payment ID cannot be null or blank");
            }
            if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("Amount must be greater than zero");
            }
        }
    }

    record Shipped(String trackingCode, LocalDate dispatchDate) implements OrderStatus {
        public Shipped {
            if (trackingCode == null || trackingCode.isBlank()) {
                throw new IllegalArgumentException("Tracking code cannot be null or blank");
            }
            if (dispatchDate == null) {
                throw new IllegalArgumentException("Dispatch date cannot be null");
            }
        }
    }

    record Cancelled(String reason) implements OrderStatus {
        public Cancelled {
            if (reason == null || reason.isBlank()) {
                throw new IllegalArgumentException("Reason cannot be null or blank");
            }
        }
    }
}