package com.joyfe.festivals.model;

import java.time.LocalDateTime;

public record Festival(Long id, String name, String city, String country, FestivalGenre genre, LocalDateTime startDateTime, LocalDateTime endDateTime, double price) {
    public Festival {
        if(id == null) {
            throw new IllegalArgumentException("El festival necesita un id");
        }
        if(name == null || name.isBlank()) {
            throw new IllegalArgumentException("El festival necesita un nombre");
        }
        if(city == null || city.isBlank() || country == null || country.isBlank()) {
            throw new IllegalArgumentException("El festival necesita una ubicación");
        }
        if (genre == null) {
            throw new IllegalArgumentException("El festival necesita un género");
        }
        if (startDateTime == null || endDateTime == null) {
            throw new IllegalArgumentException("El festival necesita fecha de inicio y fecha de fin");
        }
        if (!endDateTime.isAfter(startDateTime)) {
            throw new IllegalArgumentException("La fecha de fin no puede ser anterior a la de inicio");
        }
        if (price < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }

        name = name.strip();
        city = city.strip();
        country = country.strip();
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
