package com.pragma.messaging.usecase.message;

import com.pragma.messaging.model.messagemodel.MessageModel;
import com.pragma.messaging.model.messagemodel.gateways.MessageSenderGateway;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class MessageUseCase {

    private final MessageSenderGateway messageSenderGateway;

    public void sendMessage(MessageModel message) {
        System.out.println("SE ENVIA MENSAJE:" + message.getMessage());
        System.out.println("AL NUMERO" + message.getCellphone());
    }

}
