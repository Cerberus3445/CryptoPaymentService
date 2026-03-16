package ru.gentleman.crypto.command;

import lombok.Builder;
import org.axonframework.modelling.command.TargetAggregateIdentifier;
import ru.gentleman.common.dto.CryptoPaymentStatus;

import java.time.Instant;
import java.util.UUID;

@Builder
public record CompleteCryptoPaymentCommand(
        @TargetAggregateIdentifier
        UUID id,
        UUID orderId,
        String paymentId,
        CryptoPaymentStatus status,
        Instant updatedAt
) {
}
