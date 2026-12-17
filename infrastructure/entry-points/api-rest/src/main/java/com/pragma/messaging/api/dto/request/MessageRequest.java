package com.pragma.messaging.api.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class MessageRequest {

    @NotBlank
    private String cellphone;

    @NotBlank
    private String message;
}
