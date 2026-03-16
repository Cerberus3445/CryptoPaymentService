package ru.gentleman.crypto.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import ru.gentleman.common.dto.CryptoPaymentStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(schema = "payment", name = "crypto_payments")
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CryptoPayment {

    @Id
    private UUID id;

    private UUID orderId;

    private String paymentId;

    private BigDecimal priceAmount;

    private String priceCurrency;

    private String orderDescription;

    private String invoiceUrl;

    @Enumerated(EnumType.STRING)
    private CryptoPaymentStatus status;

    private Instant createdAt;

    private Instant updatedAt;
}
