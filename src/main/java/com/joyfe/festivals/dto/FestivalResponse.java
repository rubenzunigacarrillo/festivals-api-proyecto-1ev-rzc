package com.joyfe.festivals.dto;

import com.joyfe.festivals.model.FestivalGenre;

import java.time.LocalDateTime;

public record FestivalResponse(Long id, String name, String city, String country, FestivalGenre genre, LocalDateTime startDateTime, LocalDateTime endDateTime, double price,
                               com.joyfe.festivals.model.EventState state) {
}
