package com.pragma.messaging.api.handler;

import com.pragma.messaging.api.dto.request.MessageRequest;
import com.pragma.messaging.api.mapper.request.MessageRequestMapper;
import com.pragma.messaging.model.messagemodel.MessageModel;
import com.pragma.messaging.usecase.message.MessageUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MessageHandler {

    private final MessageUseCase messageUseCase;
    private final MessageRequestMapper messageRequestMapper;

    public void sendMessage(MessageRequest messageRequest){
        MessageModel messageModel = messageRequestMapper.toMessage(messageRequest);
        messageUseCase.sendMessage(messageModel);
    }
}
