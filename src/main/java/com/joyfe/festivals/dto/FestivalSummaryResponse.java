package com.joyfe.festivals.dto;

import com.joyfe.festivals.model.FestivalGenre;

import java.time.LocalDateTime;

public record FestivalSummaryResponse(Long id, String name, String country, LocalDateTime startDateTime) {
}
