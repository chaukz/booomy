package customer;

import java.math.BigDecimal;

public record Customer(
        String customerId,
        String name,
        BigDecimal balance
) {}