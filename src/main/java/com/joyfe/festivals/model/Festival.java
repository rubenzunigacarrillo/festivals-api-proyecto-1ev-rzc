package com.joyfe.festivals.model;

import java.time.LocalDateTime;

public record Festival(Long id, String name, String city, String country, FestivalGenre genre, LocalDateTime startDateTime, LocalDateTime endDateTime, double price) {
}
