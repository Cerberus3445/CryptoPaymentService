package ru.gentleman.crypto.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record CreatePaymentRequest(
        BigDecimal priceAmount,
        String priceCurrency,
        String payCurrency,
        String ipnCallbackUrl,
        UUID orderId,
        String orderDescription
) {
}
