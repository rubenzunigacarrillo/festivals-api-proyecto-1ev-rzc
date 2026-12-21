package com.joyfe.festivals.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class ConcertOverlapsException extends FestivalException {
    public ConcertOverlapsException(Long conflictId) {
        super("El horario del concierto se solapa con otro. Id: " + conflictId);
    }
}
