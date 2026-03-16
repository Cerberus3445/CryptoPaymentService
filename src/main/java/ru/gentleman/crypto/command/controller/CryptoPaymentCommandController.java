package ru.gentleman.crypto.command.controller;

import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.gentleman.common.dto.CryptoPaymentStatus;
import ru.gentleman.common.util.ExceptionUtils;
import ru.gentleman.crypto.command.CompleteCryptoPaymentCommand;
import ru.gentleman.crypto.dto.CryptoPaymentDto;
import ru.gentleman.crypto.dto.CryptoPaymentWebhook;
import ru.gentleman.crypto.query.FindCryptoPaymentByOrderIdQuery;

@RestController
@RequestMapping("/api/v1/crypto-payments")
@RequiredArgsConstructor
public class CryptoPaymentCommandController {

    private final CommandGateway commandGateway;

    private final QueryGateway queryGateway;

    @PostMapping("/webhook")
    public void attachLink(@RequestBody CryptoPaymentWebhook webhook) {
        CryptoPaymentDto cryptoPaymentDto = this.queryGateway.query(new FindCryptoPaymentByOrderIdQuery(webhook.orderId()),
                ResponseTypes.instanceOf(CryptoPaymentDto.class)).join();

        if(cryptoPaymentDto == null) {
            throw ExceptionUtils.notFound("error.crypto.not_found.order_id", webhook.orderId());
        }

        CompleteCryptoPaymentCommand command = CompleteCryptoPaymentCommand.builder()
                .id(cryptoPaymentDto.id())
                .orderId(webhook.orderId())
                .paymentId(webhook.paymentId())
                .status(CryptoPaymentStatus.fromString(webhook.status()))
                .build();

        this.commandGateway.sendAndWait(command);

    }
}
