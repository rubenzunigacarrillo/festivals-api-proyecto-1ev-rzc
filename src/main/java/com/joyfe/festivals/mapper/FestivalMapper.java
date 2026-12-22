package com.joyfe.festivals.mapper;

import com.joyfe.festivals.dto.FestivalRequest;
import com.joyfe.festivals.dto.FestivalResponse;
import com.joyfe.festivals.dto.FestivalStatsResponse;
import com.joyfe.festivals.dto.FestivalSummaryResponse;
import com.joyfe.festivals.model.ConcertGenre;
import com.joyfe.festivals.model.Festival;
import com.joyfe.festivals.model.FestivalStage;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class FestivalMapper {

    public Festival toEntity(Long id, FestivalRequest request) {
        return new Festival(id, request.name(), request.city(), request.country()
                , request.genre(), request.startDateTime(), request.endDateTime(), request.price()
        );
    }

    public FestivalResponse toResponse(Festival festival) {
        return new FestivalResponse(festival.id(), festival.name(), festival.city(), festival.country()
                , festival.genre(), festival.startDateTime(), festival.endDateTime(), festival.price(), festival.state().getLabel()
        );
    }

    public FestivalSummaryResponse toSummary(Festival festival) {
        return new FestivalSummaryResponse(festival.id(), festival.name(), festival.country(), festival.startDateTime(), festival.state().getLabel());
    }

    public FestivalStatsResponse toStatistics(Festival festival, int totalConcerts, Map<FestivalStage, Long> concertsByStage, Map<ConcertGenre, Long> concertsByGenre) {
        return new FestivalStatsResponse(festival.id(), festival.name()
                , totalConcerts
                , concertsByStage
                , concertsByGenre
                , festival.state().getLabel()
        );
    }
}
