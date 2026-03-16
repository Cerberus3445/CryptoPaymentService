package ru.gentleman.crypto.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record CreateCryptoPaymentResponse(
        @JsonProperty("invoice_url")
        String invoiceUrl
) {
}
