# Лабораторна робота №1: Сучасні можливості Java та Data-Oriented Programming (DOP)

**Дисципліна:** Технології розробки на платформі Java

**Студент:** Либа М. В.

**Група:** ІС-43

## Опис проєкту

Проєкт демонструє підхід Data-Oriented Programming (DOP) у сучасній Java на прикладі системи управління замовленнями:

- дані змодельовано як незмінні (immutable) `record` в ієрархії `sealed interface`;
- кожен запис винесено в окремий публічний файл у пакеті `ua.kpi.comsys.dop`;
- валідація даних виконується в конструкторах records (`IllegalArgumentException`);
- бізнес-логіка винесена в окремий клас `OrderProcessor`, окремо від даних;
- обробка варіантів виконується через `switch` expression з pattern matching без `default`;
- результат формується за допомогою Text Blocks (`"""`).

## Розрахунок варіанта

Варіант визначається за формулою `V = N mod 3`, де N це порядковий номер студента у списку групи (залікової книжки немає).

N = 9, тому V = 9 mod 3 = **0**.

Варіант 0: **Система управління замовленнями**.

## Структура проєкту

Усі файли знаходяться в пакеті `ua.kpi.comsys.dop`:

- `OrderStatus.java`: sealed interface, дозволяє лише чотири записи нижче;
- `Pending.java`: запис без полів;
- `Paid.java`: `Paid(String paymentId, BigDecimal amount)`;
- `Shipped.java`: `Shipped(String trackingCode, LocalDate dispatchDate)`;
- `Cancelled.java`: `Cancelled(String reason)`;
- `OrderProcessor.java`: метод `process(OrderStatus status)` повертає форматований текст
  для кожного статусу; при `null` кидає `IllegalArgumentException("Status cannot be null")`;
- `OrderProcessorTest.java`: юніт-тести JUnit 5 (15 тестів, покриття 100%).

## Запуск тестів

Вимоги: JDK 21 або новіша, Maven.

З командного рядка в корені репозиторію:

```
mvn test
```

Або в IntelliJ IDEA: права кнопка на `OrderProcessorTest`, потім **Run 'OrderProcessorTest'**.