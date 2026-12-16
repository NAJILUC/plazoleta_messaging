package com.pragma.messaging.api;

import com.pragma.messaging.model.messagemodel.MessageModel;
import com.pragma.messaging.usecase.message.MessageUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API Rest controller.
 * 
 * Example of how to declare and use a use case:
 * <pre>
 * private final MyUseCase useCase;
 * 
 * public String commandName() {
 *     return useCase.execute();
 * }
 * </pre>
 */
@RestController
@RequestMapping(value = "/api", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class ApiRest {

    private final MessageUseCase messageUseCase;

    @GetMapping(path = "/usecase/path")
    public String commandName() {
        messageUseCase.sendMessage(MessageModel.builder()
                .message("Hola! Este es un SMS de prueba de Plazoleta.")
                .cellphone("+57318576453")
                .build());
        return "Value from use case v1";
    }

}
