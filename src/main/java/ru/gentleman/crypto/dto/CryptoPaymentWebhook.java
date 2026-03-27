package ru.gentleman.crypto.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.UUID;


public record CryptoPaymentWebhook(

        @JsonProperty("order_id")
        UUID orderId,

        @JsonProperty("payment_id")
        String paymentId,

        @JsonProperty("payment_status")
        String status

) {
}
