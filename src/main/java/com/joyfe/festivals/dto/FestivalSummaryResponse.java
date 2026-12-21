package com.joyfe.festivals.dto;

import java.time.LocalDateTime;

public record FestivalSummaryResponse(Long id, String name, String country, LocalDateTime startDateTime,
                                      com.joyfe.festivals.model.EventState state) {
}
