package com.pragma.messaging.usecase.message;

import com.pragma.messaging.model.messagemodel.MessageModel;
import com.pragma.messaging.model.messagemodel.gateways.MessageSenderGateway;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.ArgumentCaptor;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class MessageUseCaseTest {

    @Mock
    private MessageSenderGateway messageSenderGateway;

    @InjectMocks
    private MessageUseCase messageUseCase;

    @Test
    void shouldSendMessageSuccessfully() {
        // Given
        MessageModel message = MessageModel.builder()
                .cellphone("3001234567")
                .message("Tu pedido está listo. PIN: 123456")
                .build();

        ArgumentCaptor<MessageModel> messageCaptor =
                ArgumentCaptor.forClass(MessageModel.class);

        // When
        messageUseCase.sendMessage(message);

        // Then
        verify(messageSenderGateway).send(messageCaptor.capture());
        MessageModel sentMessage = messageCaptor.getValue();
        assertEquals(message.getCellphone(), sentMessage.getCellphone());
        assertEquals(message.getMessage(), sentMessage.getMessage());
    }
}