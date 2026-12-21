package com.joyfe.festivals.dto;

import com.joyfe.festivals.model.ConcertGenre;
import com.joyfe.festivals.model.FestivalStage;

import java.time.LocalDateTime;

public record ConcertResponse(Long id, String artist, Long festivalId, String festivalName, FestivalStage stage, ConcertGenre genre, LocalDateTime startDateTime, LocalDateTime endDateTime,
                              String state) {
}
