package com.joyfe.festivals.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.time.LocalDateTime;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class InvalidConcertTimeException extends FestivalException{
    public InvalidConcertTimeException(String message) {
        super(message);
    }
}
