package ru.gentleman.crypto.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

import java.math.BigDecimal;
import java.util.UUID;

@Builder
public record CreateCryptoPaymentRequest(
        @JsonProperty("price_amount")
        BigDecimal priceAmount,
        @JsonProperty("price_currency")
        String priceCurrency,
        @JsonProperty("ipn_callback_url")
        String ipnCallbackUrl,
        @JsonProperty("order_id")
        UUID orderId,
        @JsonProperty("order_description")
        String orderDescription,
        @JsonProperty("success_url")
        String successUrl,
        @JsonProperty("cancel_url")
        String cancelUrl
) {
}
