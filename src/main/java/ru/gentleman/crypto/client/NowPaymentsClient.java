package ru.gentleman.crypto.client;

import ru.gentleman.crypto.dto.CreateCryptoPaymentRequest;
import ru.gentleman.crypto.dto.CreateCryptoPaymentResponse;

public interface NowPaymentsClient {

    CreateCryptoPaymentResponse create(CreateCryptoPaymentRequest request);
}
