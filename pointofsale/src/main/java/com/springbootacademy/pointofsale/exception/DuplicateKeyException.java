package com.springbootacademy.pointofsale.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.CONFLICT) // 409 Conflict is standard for duplicate data
public class DuplicateKeyException extends RuntimeException {

    public DuplicateKeyException(String message) {
        super(message); // Passes the message to RuntimeException
    }
}