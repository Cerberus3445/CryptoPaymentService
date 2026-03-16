package ru.gentleman.crypto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.gentleman.crypto.entity.CryptoPayment;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface CryptoPaymentRepository extends JpaRepository<CryptoPayment, UUID> {

    Optional<CryptoPayment> findByOrderId(UUID orderId);
}
