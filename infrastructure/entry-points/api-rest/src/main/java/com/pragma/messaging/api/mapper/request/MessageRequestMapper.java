package com.pragma.messaging.api.mapper.request;

import com.pragma.messaging.api.dto.request.MessageRequest;
import com.pragma.messaging.model.messagemodel.MessageModel;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface MessageRequestMapper {

    MessageModel toMessage(MessageRequest messageRequest);
}
