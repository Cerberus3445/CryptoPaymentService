package ru.gentleman.crypto.command.aggregate;

import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandExecutionException;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import ru.gentleman.common.command.CreateCryptoPaymentCommand;
import ru.gentleman.common.dto.CryptoPaymentStatus;
import ru.gentleman.common.event.CryptoPaymentCompletedEvent;
import ru.gentleman.common.event.CryptoPaymentCreatedEvent;
import ru.gentleman.common.event.PaymentLinkAttachedEvent;
import ru.gentleman.crypto.command.AttachPaymentLinkCommand;
import ru.gentleman.crypto.command.CompleteCryptoPaymentCommand;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Slf4j
@Aggregate
@SuppressWarnings({"unused", "FieldCanBeLocal"})
public class CryptoPaymentAggregate {

    @AggregateIdentifier
    private UUID id;

    private UUID orderId;

    private String paymentId;

    private BigDecimal priceAmount;

    private String priceCurrency;

    private String ipnCallbackUrl;

    private String orderDescription;

    private String successUrl;

    private String cancelUrl;

    private String invoiceUrl;

    private CryptoPaymentStatus status;

    private Instant createdAt;

    private Instant updatedAt;

    public CryptoPaymentAggregate() {

    }

    @CommandHandler
    public CryptoPaymentAggregate(CreateCryptoPaymentCommand command) {
        CryptoPaymentCreatedEvent event = CryptoPaymentCreatedEvent.builder()
                .id(command.id())
                .orderId(command.orderId())
                .ipnCallbackUrl(command.ipnCallbackUrl())
                .orderDescription(command.orderDescription())
                .priceAmount(command.priceAmount())
                .priceCurrency(command.priceCurrency())
                .cancelUrl(command.cancelUrl())
                .successUrl(command.successUrl())
                .createdAt(command.createdAt())
                .updatedAt(command.updatedAt())
                .build();

        AggregateLifecycle.apply(event);
    }

    @EventSourcingHandler
    public void on(CryptoPaymentCreatedEvent event) {
        this.id = event.id();
        this.priceAmount = event.priceAmount();
        this.priceCurrency = event.priceCurrency();
        this.ipnCallbackUrl = event.ipnCallbackUrl();
        this.orderId = event.orderId();
        this.orderDescription = event.orderDescription();
        this.cancelUrl = event.cancelUrl();
        this.successUrl = event.successUrl();
        this.createdAt = event.createdAt();
        this.updatedAt = event.updatedAt();
    }

    @CommandHandler
    public void handle(AttachPaymentLinkCommand command) {
        PaymentLinkAttachedEvent event = PaymentLinkAttachedEvent.builder()
                .id(command.id())
                .orderId(command.orderId())
                .invoiceUrl(command.invoiceUrl())
                .updatedAt(command.updatedAt())
                .build();

        AggregateLifecycle.apply(event);
    }

    @EventSourcingHandler
    public void on(PaymentLinkAttachedEvent event) {
        this.invoiceUrl = event.invoiceUrl();
        this.updatedAt = event.updatedAt();
    }

    @CommandHandler
    public void on(CompleteCryptoPaymentCommand command) {
        if(paymentId != null) {
            throw new CommandExecutionException(
                    "error.question.not_found",
                    null,
                    command.orderId()
            );
        }

        CryptoPaymentCompletedEvent event = CryptoPaymentCompletedEvent.builder()
                .id(command.id())
                .orderId(command.orderId())
                .paymentId(command.paymentId())
                .cryptoPaymentStatus(command.status())
                .updatedAt(Instant.now())
                .build();

        AggregateLifecycle.apply(event);
    }

    @EventHandler
    public void on(CryptoPaymentCompletedEvent event) {
        this.paymentId = event.paymentId();
        this.status = event.cryptoPaymentStatus();
        this.updatedAt = event.updatedAt();
    }
}
