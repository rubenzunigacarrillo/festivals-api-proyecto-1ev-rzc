package com.joyfe.festivals.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class FestivalNameAlreadyExistsException extends FestivalException {
    public FestivalNameAlreadyExistsException(String name) {
        super("El festival " + name + " ya existe");
    }
}
