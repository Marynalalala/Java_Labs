package ua.kpi.comsys.dop;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Обробник статусів замовлення
 * Містить бізнес-логіку, дані зберігаються окремо в записах OrderStatus
 */
public class OrderProcessor {

    /**
     * Формує текстовий опис статусу замовлення.
     *
     * @param status статус замовлення
     * @return текст за шаблоном для відповідного статусу
     * @throws IllegalArgumentException якщо status дорівнює null
     */
    public String process(OrderStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Status cannot be null");
        }

        // switch без default: компілятор перевіряє, що охоплено всі варіанти sealed-типу
        return switch (status) {
            case Pending pending -> """
                    Order Status: PENDING
                    Details: Order is currently pending processing.
                    """;
            case Paid(String paymentId, BigDecimal amount) -> """
                    Order Status: PAID
                    Details: Payment ID: %s, Amount: $%s
                    """.formatted(paymentId, amount);
            case Shipped(String trackingCode, LocalDate dispatchDate) -> """
                    Order Status: SHIPPED
                    Details: Tracking Code: %s, Dispatch Date: %s
                    """.formatted(trackingCode, dispatchDate);
            case Cancelled(String reason) -> """
                    Order Status: CANCELLED
                    Details: Reason: %s
                    """.formatted(reason);
        };
    }
}