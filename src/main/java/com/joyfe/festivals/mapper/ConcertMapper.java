package com.joyfe.festivals.mapper;

import com.joyfe.festivals.dto.*;
import com.joyfe.festivals.model.Concert;
import com.joyfe.festivals.model.Festival;
import org.springframework.stereotype.Component;

@Component
public class ConcertMapper {

    public Concert toEntity(Long id, ConcertRequest request) {
        return new Concert(id, request.artist(), request.festivalId(), request.stage()
            , request.genre(), request.startDateTime(), request.endDateTime()
        );
    }

    public ConcertResponse toResponse(Concert concert, Festival festival) {
        return new ConcertResponse(concert.id(), concert.artist(), concert.festivalId(), festival.name(), concert.stage()
            , concert.genre(), concert.startDateTime(), concert.endDateTime(), concert.state().getLabel()
        );
    }
}
