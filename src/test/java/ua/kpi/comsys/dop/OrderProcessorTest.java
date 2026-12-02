package ua.kpi.comsys.dop;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OrderProcessorTest {

    private OrderProcessor processor;

    @BeforeEach
    void setUp() {
        processor = new OrderProcessor();
    }

    //process(): усі гілки switch

    @Test
    void processPending() {
        String expected = """
                Order Status: PENDING
                Details: Order is currently pending processing.
                """;
        assertEquals(expected, processor.process(new OrderStatus.Pending()));
    }

    @Test
    void processPaid() {
        String expected = """
                Order Status: PAID
                Details: Payment ID: PAY-123, Amount: $99.99
                """;
        OrderStatus status = new OrderStatus.Paid("PAY-123", new BigDecimal("99.99"));
        assertEquals(expected, processor.process(status));
    }

    @Test
    void processShipped() {
        String expected = """
                Order Status: SHIPPED
                Details: Tracking Code: TRK-777, Dispatch Date: 2026-12-02
                """;
        OrderStatus status = new OrderStatus.Shipped("TRK-777", LocalDate.of(2026, 12, 2));
        assertEquals(expected, processor.process(status));
    }

    @Test
    void processCancelled() {
        String expected = """
                Order Status: CANCELLED
                Details: Reason: Customer request
                """;
        OrderStatus status = new OrderStatus.Cancelled("Customer request");
        assertEquals(expected, processor.process(status));
    }

    //process(): null

    @Test
    void processNullThrows() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> processor.process(null));
        assertEquals("Status cannot be null", ex.getMessage());
    }

    //Валідація Paid

    @Test
    void paidNullPaymentIdThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new OrderStatus.Paid(null, BigDecimal.TEN));
    }

    @Test
    void paidBlankPaymentIdThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new OrderStatus.Paid("   ", BigDecimal.TEN));
    }

    @Test
    void paidNullAmountThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new OrderStatus.Paid("PAY-1", null));
    }

    @Test
    void paidZeroAmountThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new OrderStatus.Paid("PAY-1", BigDecimal.ZERO));
    }

    @Test
    void paidNegativeAmountThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new OrderStatus.Paid("PAY-1", new BigDecimal("-5")));
    }

    //Валідація Shipped

    @Test
    void shippedNullTrackingCodeThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new OrderStatus.Shipped(null, LocalDate.now()));
    }

    @Test
    void shippedBlankTrackingCodeThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new OrderStatus.Shipped("  ", LocalDate.now()));
    }

    @Test
    void shippedNullDateThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new OrderStatus.Shipped("TRK-1", null));
    }

    //Валідація Cancelled

    @Test
    void cancelledNullReasonThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new OrderStatus.Cancelled(null));
    }

    @Test
    void cancelledBlankReasonThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new OrderStatus.Cancelled("  "));
    }
}