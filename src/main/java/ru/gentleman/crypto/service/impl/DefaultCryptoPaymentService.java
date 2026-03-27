package ru.gentleman.crypto.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.gentleman.common.event.CryptoPaymentCompletedEvent;
import ru.gentleman.common.event.PaymentLinkAttachedEvent;
import ru.gentleman.common.util.ExceptionUtils;
import ru.gentleman.crypto.cache.CacheClear;
import ru.gentleman.crypto.dto.CryptoPaymentDto;
import ru.gentleman.crypto.entity.CryptoPayment;
import ru.gentleman.crypto.mapper.CryptoPaymentMapper;
import ru.gentleman.crypto.repository.CryptoPaymentRepository;
import ru.gentleman.crypto.service.CryptoPaymentService;

import java.util.UUID;

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class DefaultCryptoPaymentService implements CryptoPaymentService {

    private final CryptoPaymentRepository cryptoPaymentRepository;

    private final CryptoPaymentMapper cryptoPaymentMapper;

    private final CacheClear cacheClear;

    @Override
    @Cacheable(value = "cryptoPayment", key = "#id")
    public CryptoPaymentDto get(UUID id) {
        log.info("get {}", id);

        CryptoPayment cryptoPayment = this.cryptoPaymentRepository.findById(id)
                .orElse(null);

        return this.cryptoPaymentMapper.toDto(cryptoPayment);
    }

    @Override
    @Cacheable(value = "cryptoPaymentByOrderId", key = "#orderId")
    public CryptoPaymentDto getByOrderId(UUID orderId) {
        log.info("getByOrderId {}", orderId);

        CryptoPayment cryptoPayment = this.cryptoPaymentRepository.findByOrderId(orderId)
                .orElse(null);

        return this.cryptoPaymentMapper.toDto(cryptoPayment);
    }

    @Override
    public void save(CryptoPaymentDto cryptoPaymentDto) {
        log.info("save {}", cryptoPaymentDto);

        CryptoPayment mappedCryptoPayment = this.cryptoPaymentMapper.toEntity(cryptoPaymentDto);

        this.cryptoPaymentRepository.save(mappedCryptoPayment);
    }

    @Override
    @CacheEvict(value = "cryptoPaymentByOrderId", key = "#event.orderId()")
    public void attachLink(PaymentLinkAttachedEvent event) {
        log.info("attachLink {}", event);

        CryptoPayment cryptoPayment = this.cryptoPaymentRepository.findById(event.id())
                .orElseThrow(() -> ExceptionUtils.notFound("error.payment.not_found", event.orderId()));

        cryptoPayment.setInvoiceUrl(event.invoiceUrl());

        this.cacheClear.clearCryptoPayment(cryptoPayment.getId());
    }

    @Override
    @CacheEvict(value = "cryptoPaymentByOrderId", key = "#event.orderId()")
    public void updateStatus(CryptoPaymentCompletedEvent event) {
        log.info("updateStatus {}", event);

        CryptoPayment cryptoPayment = this.cryptoPaymentRepository.findByOrderId(event.orderId())
                .orElseThrow(() -> ExceptionUtils.notFound("error.payment.not_found", event.orderId()));

        cryptoPayment.setStatus(event.cryptoPaymentStatus());
        cryptoPayment.setPaymentId(event.paymentId());
        cryptoPayment.setUpdatedAt(event.updatedAt());

        this.cacheClear.clearCryptoPayment(cryptoPayment.getId());
    }

    @Override
    public boolean existsById(UUID id) {
        log.info("exists {}", id);

        return this.cryptoPaymentRepository.existsById(id);
    }
}
