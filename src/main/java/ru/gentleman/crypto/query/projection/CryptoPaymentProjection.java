package ru.gentleman.crypto.query.projection;

import lombok.RequiredArgsConstructor;
import org.axonframework.config.ProcessingGroup;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;
import ru.gentleman.common.event.CryptoPaymentCompletedEvent;
import ru.gentleman.common.event.CryptoPaymentCreatedEvent;
import ru.gentleman.common.event.PaymentLinkAttachedEvent;
import ru.gentleman.crypto.dto.CryptoPaymentDto;
import ru.gentleman.crypto.service.CryptoPaymentService;

@Component
@RequiredArgsConstructor
@ProcessingGroup("crypto-payment-group")
public class CryptoPaymentProjection {

    private final CryptoPaymentService cryptoPaymentService;

    @EventHandler
    public void on(CryptoPaymentCreatedEvent event) {
        CryptoPaymentDto newCryptoPayment = CryptoPaymentDto.builder()
                .id(event.id())
                .orderId(event.orderId())
                .orderDescription(event.orderDescription())
                .priceAmount(event.priceAmount())
                .priceCurrency(event.priceCurrency())
                .createdAt(event.createdAt())
                .updatedAt(event.updatedAt())
                .build();

        this.cryptoPaymentService.save(newCryptoPayment);
    }

    @EventHandler
    public void on(PaymentLinkAttachedEvent event) {
        this.cryptoPaymentService.attachLink(event);
    }

    @EventHandler
    public void on(CryptoPaymentCompletedEvent event) {
        this.cryptoPaymentService.updateStatus(event);
    }
}
