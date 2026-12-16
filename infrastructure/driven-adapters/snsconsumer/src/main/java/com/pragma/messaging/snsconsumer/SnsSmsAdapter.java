package com.pragma.messaging.snsconsumer;

import com.pragma.messaging.model.messagemodel.MessageModel;
import com.pragma.messaging.model.messagemodel.gateways.MessageSenderGateway;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.services.sns.SnsClient;
import software.amazon.awssdk.services.sns.model.MessageAttributeValue;
import software.amazon.awssdk.services.sns.model.PublishRequest;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class SnsSmsAdapter implements MessageSenderGateway {

    private final SnsClient snsClient;

    @Value("${aws.sms.sender-id}")
    private String senderId;

    @Override
    public void send(MessageModel messageModel) {

        Map<String, MessageAttributeValue> attributes = Map.of(
                "AWS.SNS.SMS.SenderID",
                MessageAttributeValue.builder()
                        .dataType("String")
                        .stringValue(senderId)
                        .build(),
                "AWS.SNS.SMS.SMSType",
                MessageAttributeValue.builder()
                        .dataType("String")
                        .stringValue("Transactional")
                        .build()
        );

        PublishRequest request = PublishRequest.builder()
                .phoneNumber(messageModel.getCellphone())
                .message(messageModel.getMessage())
                .messageAttributes(attributes)
                .build();
        var response = snsClient.publish(request);

        System.out.println("SMS aceptado por AWS SNS. MessageId: "
                + response.messageId());
    }
}