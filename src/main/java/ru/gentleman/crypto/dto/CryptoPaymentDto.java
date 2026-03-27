package ru.gentleman.crypto.dto;

import lombok.Builder;
import ru.gentleman.common.dto.CryptoPaymentStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Builder //TODO проблемы с status и настроить идемпотентность
public record CryptoPaymentDto(
        UUID id,
        UUID orderId,
        String paymentId,
        BigDecimal priceAmount,
        CryptoPaymentStatus status,
        String priceCurrency,
        String orderDescription,
        String invoiceUrl,
        Instant createdAt,
        Instant updatedAt
) {
}
