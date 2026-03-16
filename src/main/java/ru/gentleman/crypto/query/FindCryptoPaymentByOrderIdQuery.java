package ru.gentleman.crypto.query;

import java.util.UUID;

public record FindCryptoPaymentByOrderIdQuery(
        UUID orderId
) {
}
