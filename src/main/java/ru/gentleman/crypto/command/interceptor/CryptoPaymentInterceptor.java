package ru.gentleman.crypto.command.interceptor;

import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.CommandMessage;
import org.axonframework.messaging.MessageDispatchInterceptor;
import org.springframework.stereotype.Component;
import ru.gentleman.common.util.ExceptionUtils;
import ru.gentleman.crypto.command.AttachPaymentLinkCommand;
import ru.gentleman.crypto.command.CompleteCryptoPaymentCommand;
import ru.gentleman.crypto.service.CryptoPaymentService;

import javax.annotation.Nonnull;
import java.util.List;
import java.util.function.BiFunction;

@Component
@RequiredArgsConstructor
public class CryptoPaymentInterceptor implements MessageDispatchInterceptor<CommandMessage<?>> {

    private final CryptoPaymentService cryptoPaymentService;

    @Nonnull
    @Override
    public BiFunction<Integer, CommandMessage<?>, CommandMessage<?>> handle(@Nonnull List<? extends CommandMessage<?>> messages) {
        return (index, command) -> {
            if(AttachPaymentLinkCommand.class.equals(command.getPayloadType())) {
                AttachPaymentLinkCommand attachPaymentLinkCommand = (AttachPaymentLinkCommand) command.getPayload();

                if(!this.cryptoPaymentService.existsById(attachPaymentLinkCommand.id())) {
                    ExceptionUtils.notFound("error.crypto.not_found", attachPaymentLinkCommand.id());
                }
            } else if(CompleteCryptoPaymentCommand.class.equals(command.getPayloadType())) {
                CompleteCryptoPaymentCommand completeCryptoPaymentCommand = (CompleteCryptoPaymentCommand) command.getPayload();

                if(!this.cryptoPaymentService.existsById(completeCryptoPaymentCommand.id())) {
                    ExceptionUtils.notFound("error.crypto.not_found", completeCryptoPaymentCommand.id());
                }
            }

            return command;
        };
    }
}
