package com.pragma.messaging.api;

import com.pragma.messaging.api.dto.request.MessageRequest;
import com.pragma.messaging.api.handler.MessageHandler;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/messages", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
@PreAuthorize("hasRole('Empleado')")
public class MessageController {

    private final MessageHandler messageHandler;

    @PostMapping
    public ResponseEntity<Void> sendMessage(@RequestBody @Valid MessageRequest messageRequest) {
        messageHandler.sendMessage(messageRequest);
        return ResponseEntity.noContent().build();
    }

}
