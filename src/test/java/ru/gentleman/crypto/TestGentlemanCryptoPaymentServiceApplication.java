package ru.gentleman.crypto;

import org.springframework.boot.SpringApplication;

public class TestGentlemanCryptoPaymentServiceApplication {

    public static void main(String[] args) {
        SpringApplication.from(GentlemanCryptoPaymentServiceApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
