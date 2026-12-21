package com.joyfe.festivals.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class FestivalHasConcertsException extends FestivalException {
    public FestivalHasConcertsException() {
        super("No se puede borrar un festival con conciertos registrados");
    }
}
