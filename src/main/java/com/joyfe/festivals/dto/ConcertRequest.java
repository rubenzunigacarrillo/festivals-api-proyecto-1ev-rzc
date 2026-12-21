package com.joyfe.festivals.dto;

import com.joyfe.festivals.model.ConcertGenre;
import com.joyfe.festivals.model.FestivalStage;

import java.time.LocalDateTime;

public record ConcertRequest(String artist, Long festivalId, FestivalStage stage, ConcertGenre genre, LocalDateTime startDateTime, LocalDateTime endDateTime) {
}
