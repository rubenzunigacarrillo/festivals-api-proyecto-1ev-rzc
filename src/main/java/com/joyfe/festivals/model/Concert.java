package com.joyfe.festivals.model;

import java.time.LocalDateTime;

public record Concert(Long id, String artist, Long festivalId, FestivalStage stage, ConcertGenre genre, LocalDateTime startDateTime, LocalDateTime endDateTime) {

    public Concert {
        if(id == null) {
            throw new IllegalArgumentException("Un concierto necesita un id");
        }
        if(festivalId == null) {
            throw new IllegalArgumentException("Un concierto necesita un id de festival");
        }
        if(artist == null || artist.isBlank()) {
            throw new IllegalArgumentException("El concierto necesita un artista");
        }
        if (stage == null) {
            throw new IllegalArgumentException("El concierto necesita un escenario");
        }
        if (genre == null) {
            throw new IllegalArgumentException("El concierto necesita un género");
        }
        if (startDateTime == null || endDateTime == null) {
            throw new IllegalArgumentException("El concierto necesita una fecha de inicio y fecha de fin");
        }
        if (!endDateTime.isAfter(startDateTime)) {
            throw new IllegalArgumentException("La fecha de fin no puede ser anterior a la de inicio");
        }

        artist = artist.strip();
    }

    public EventState state() {
        LocalDateTime now = LocalDateTime.now();
        if(now.isBefore(startDateTime)) {
            return EventState.UPCOMING;
        }
        if(now.isBefore(endDateTime)) {
            return EventState.IN_PROGRESS;
        }
        return EventState.FINISHED;
    }
}
