package com.joyfe.festivals.model;

import java.time.LocalDateTime;

public record Concert(Long id, String artist, Long festivalId, FestivalStage stage, ConcertGenre genre, LocalDateTime startDateTime, LocalDateTime endDateTime) {
}
