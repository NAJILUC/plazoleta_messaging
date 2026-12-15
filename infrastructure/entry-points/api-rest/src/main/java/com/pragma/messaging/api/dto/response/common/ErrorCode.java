package com.pragma.messaging.api.dto.response.common;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {

    //GENERIC
    INVALID_FIELDS("GE01", "Campos inválidos", HttpStatus.BAD_REQUEST),

    // SECURITY
    ACCESS_DENIED("SE02", "No tienes permisos para realizar esta operación", HttpStatus.FORBIDDEN),
    AUTHENTICATION_REQUIRED("SE03", "Se requiere una autenticación válida", HttpStatus.UNAUTHORIZED),

    ;

    private final String code;
    private final String description;
    private final HttpStatus httpStatus;
}
