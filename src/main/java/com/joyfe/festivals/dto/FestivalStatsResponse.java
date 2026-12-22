package com.joyfe.festivals.dto;

import com.joyfe.festivals.model.ConcertGenre;
import com.joyfe.festivals.model.FestivalStage;

import java.util.Map;

public record FestivalStatsResponse(Long festivalId, String festivalName, int totalConcerts, Map<FestivalStage, Long> concertsByStage, Map<ConcertGenre, Long> concertsByGenre, String state) {
}
