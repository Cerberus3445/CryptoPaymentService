package ru.gentleman.crypto.mapper;

import org.mapstruct.Mapper;
import ru.gentleman.crypto.dto.CryptoPaymentDto;
import ru.gentleman.crypto.entity.CryptoPayment;

@Mapper(componentModel = "spring")
public interface CryptoPaymentMapper {

    CryptoPaymentDto toDto(CryptoPayment cryptoPayment);

    CryptoPayment toEntity(CryptoPaymentDto cryptoPaymentDto);
}
