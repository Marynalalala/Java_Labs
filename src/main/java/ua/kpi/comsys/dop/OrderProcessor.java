package ua.kpi.comsys.dop;

public class OrderProcessor {

    public String process(OrderStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Status cannot be null");
        }

        return switch (status) {
            case OrderStatus.Pending pending -> """
                    Order Status: PENDING
                    Details: Order is currently pending processing.
                    """;
            case OrderStatus.Paid(String paymentId, java.math.BigDecimal amount) -> """
                    Order Status: PAID
                    Details: Payment ID: %s, Amount: $%s
                    """.formatted(paymentId, amount);
            case OrderStatus.Shipped(String trackingCode, java.time.LocalDate dispatchDate) -> """
                    Order Status: SHIPPED
                    Details: Tracking Code: %s, Dispatch Date: %s
                    """.formatted(trackingCode, dispatchDate);
            case OrderStatus.Cancelled(String reason) -> """
                    Order Status: CANCELLED
                    Details: Reason: %s
                    """.formatted(reason);
        };
    }
}