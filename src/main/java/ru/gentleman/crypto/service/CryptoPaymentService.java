package ru.gentleman.crypto.service;

import ru.gentleman.common.event.CryptoPaymentCompletedEvent;
import ru.gentleman.common.event.PaymentLinkAttachedEvent;
import ru.gentleman.crypto.dto.CryptoPaymentDto;

import java.util.UUID;

public interface CryptoPaymentService {

    CryptoPaymentDto get(UUID id);

    CryptoPaymentDto getByOrderId(UUID orderId);

    void save(CryptoPaymentDto cryptoPaymentDto);

    void attachLink(PaymentLinkAttachedEvent event);

    void updateStatus(CryptoPaymentCompletedEvent event);

    boolean existsById(UUID id);
}
