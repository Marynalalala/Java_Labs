package ua.kpi.comsys.dop;

/**
 * Статус замовлення.
 * Запечатаний інтерфейс: допустимі лише Pending, Paid, Shipped та Cancelled.
 */
public sealed interface OrderStatus permits Pending, Paid, Shipped, Cancelled {
}