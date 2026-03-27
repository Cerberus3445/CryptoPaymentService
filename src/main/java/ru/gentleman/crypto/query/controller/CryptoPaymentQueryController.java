package ru.gentleman.crypto.query.controller;

import lombok.RequiredArgsConstructor;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;
import ru.gentleman.common.util.ExceptionUtils;
import ru.gentleman.crypto.dto.CryptoPaymentDto;
import ru.gentleman.crypto.query.FindCryptoPaymentByIdQuery;
import ru.gentleman.crypto.query.FindCryptoPaymentByOrderIdQuery;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/crypto-payments")
@RequiredArgsConstructor
public class CryptoPaymentQueryController {

    private final QueryGateway queryGateway;

    @GetMapping("/{id}")
    public CryptoPaymentDto get(@PathVariable("id") UUID id) {
        CryptoPaymentDto cryptoPaymentDto = this.queryGateway.query(new FindCryptoPaymentByIdQuery(id),
                ResponseTypes.instanceOf(CryptoPaymentDto.class)).join();

        if(cryptoPaymentDto == null) {
            throw ExceptionUtils.notFound("error.crypto.not_found", id);
        }

        return cryptoPaymentDto;
    }

    @GetMapping(params = "orderId")
    public CryptoPaymentDto getByOrderId(@RequestParam("orderId") UUID orderId) {
        CryptoPaymentDto cryptoPaymentDto = this.queryGateway.query(new FindCryptoPaymentByOrderIdQuery(orderId),
                ResponseTypes.instanceOf(CryptoPaymentDto.class)).join();

        if(cryptoPaymentDto == null) {
            throw ExceptionUtils.notFound("error.crypto.not_found.order_id", orderId);
        }

        return cryptoPaymentDto;
    }

}
