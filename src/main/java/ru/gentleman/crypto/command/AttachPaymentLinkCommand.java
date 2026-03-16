package ru.gentleman.crypto.command;

import lombok.Builder;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.time.Instant;
import java.util.UUID;

@Builder
public record AttachPaymentLinkCommand(
        @TargetAggregateIdentifier
        UUID id,
        UUID orderId,
        String invoiceUrl,
        Instant updatedAt
) {
}
