package com.pragma.messaging.usecase.message;

import com.pragma.messaging.model.messagemodel.MessageModel;
import com.pragma.messaging.model.messagemodel.gateways.MessageSenderGateway;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class MessageUseCase {

    private final MessageSenderGateway messageSenderGateway;

    public void sendMessage(MessageModel message) {
        messageSenderGateway.send(MessageModel.builder()
                .cellphone(message.getCellphone())
                .message(message.getMessage())
                .build());
    }

}
