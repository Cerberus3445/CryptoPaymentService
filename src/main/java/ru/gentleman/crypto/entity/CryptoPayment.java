package ru.gentleman.crypto.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.math.BigDecimal;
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

    private BigDecimal priceAmount;

    private String priceCurrency;

    private String payCurrency;

    private String ipnCallbackUrl;

    private UUID orderId;

    private String orderDescription;
}
