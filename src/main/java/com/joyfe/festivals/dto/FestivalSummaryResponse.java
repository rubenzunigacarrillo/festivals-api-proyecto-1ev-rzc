package com.joyfe.festivals.dto;

import java.time.LocalDateTime;

public record FestivalSummaryResponse(Long id, String name, String country, LocalDateTime startDateTime,
                                      String state) {
}
