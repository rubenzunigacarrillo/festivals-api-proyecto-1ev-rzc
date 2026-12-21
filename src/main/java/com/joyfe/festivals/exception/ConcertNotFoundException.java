package com.joyfe.festivals.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class ConcertNotFoundException extends RuntimeException {
    public ConcertNotFoundException(Long id) {
        super("No existe ningún concierto con el id " + id);
    }
}
