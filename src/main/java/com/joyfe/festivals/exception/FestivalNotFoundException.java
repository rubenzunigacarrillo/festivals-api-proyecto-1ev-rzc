package com.joyfe.festivals.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class FestivalNotFoundException extends FestivalException {
    public FestivalNotFoundException(Long id) {
        super("No existe ningún festival con el id " + id);
    }
}
