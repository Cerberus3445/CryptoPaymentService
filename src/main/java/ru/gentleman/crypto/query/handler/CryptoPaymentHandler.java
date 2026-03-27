package ru.gentleman.crypto.query.handler;

import lombok.RequiredArgsConstructor;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;
import ru.gentleman.crypto.dto.CryptoPaymentDto;
import ru.gentleman.crypto.query.FindCryptoPaymentByIdQuery;
import ru.gentleman.crypto.query.FindCryptoPaymentByOrderIdQuery;
import ru.gentleman.crypto.service.CryptoPaymentService;

@Component
@RequiredArgsConstructor
public class CryptoPaymentHandler {

    private final CryptoPaymentService cryptoPaymentService;

    @QueryHandler
    public CryptoPaymentDto on(FindCryptoPaymentByIdQuery query) {
        return this.cryptoPaymentService.get(query.id());
    }

    @QueryHandler
    public CryptoPaymentDto on(FindCryptoPaymentByOrderIdQuery query) {
        return this.cryptoPaymentService.getByOrderId(query.orderId());
    }

}
