package ru.gentleman.crypto.query.projection;

import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.config.ProcessingGroup;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;
import ru.gentleman.common.event.CryptoPaymentCreatedEvent;
import ru.gentleman.crypto.client.NowPaymentsClient;
import ru.gentleman.crypto.command.AttachPaymentLinkCommand;
import ru.gentleman.crypto.dto.CreateCryptoPaymentRequest;
import ru.gentleman.crypto.dto.CreateCryptoPaymentResponse;

import java.time.Instant;

@Component
@ProcessingGroup("payment-integration")
@RequiredArgsConstructor
public class NowPaymentsGateway {

    private final NowPaymentsClient nowPaymentsClient;

    private final CommandGateway commandGateway;

    @EventHandler
    public void on(CryptoPaymentCreatedEvent event) {
        CreateCryptoPaymentRequest request = CreateCryptoPaymentRequest.builder()
                .cancelUrl(event.cancelUrl())
                .ipnCallbackUrl(event.ipnCallbackUrl())
                .orderDescription(event.orderDescription())
                .orderId(event.orderId())
                .priceAmount(event.priceAmount())
                .priceCurrency(event.priceCurrency())
                .successUrl(event.successUrl())
                .build();

        CreateCryptoPaymentResponse response = this.nowPaymentsClient.create(request);

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        this.commandGateway.send(AttachPaymentLinkCommand.builder()
                .id(event.id())
                .orderId(event.orderId())
                .invoiceUrl(response.invoiceUrl())
                .updatedAt(Instant.now())
                .build());
    }
}
