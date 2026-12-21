package com.joyfe.festivals.service;

import com.joyfe.festivals.dto.ConcertRequest;
import com.joyfe.festivals.dto.ConcertResponse;
import com.joyfe.festivals.dto.FestivalResponse;
import com.joyfe.festivals.exception.ConcertNotFoundException;
import com.joyfe.festivals.exception.ConcertOverlapsException;
import com.joyfe.festivals.exception.FestivalNotFoundException;
import com.joyfe.festivals.exception.InvalidConcertTimeException;
import com.joyfe.festivals.mapper.ConcertMapper;
import com.joyfe.festivals.model.Concert;
import com.joyfe.festivals.model.Festival;
import com.joyfe.festivals.model.FestivalStage;
import com.joyfe.festivals.repository.ConcertRepository;
import com.joyfe.festivals.repository.FestivalRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConcertService {

    private final ConcertRepository concertRepository;
    private final ConcertMapper concertMapper;
    private final FestivalRepository festivalRepository;

    public ConcertService(ConcertRepository concertRepository, ConcertMapper concertMapper, FestivalRepository festivalRepository) {
        this.concertRepository = concertRepository;
        this.concertMapper = concertMapper;
        this.festivalRepository = festivalRepository;
    }

    public List<ConcertResponse> findAll(FestivalStage stage, Long festivalId) {
        return concertRepository.findAll().stream()
                .filter(c -> stage == null || c.stage().equals(stage))
                .filter(c -> festivalId == null || c.festivalId().equals(festivalId))
                .map(c -> concertMapper.toResponse(c, getFestivalById(c.festivalId())))
                .toList();
    }

    public ConcertResponse findById(Long id) {
        Concert concert = getById(id);
        return concertMapper.toResponse(concert, getFestivalById(concert.festivalId()));
    }

    public ConcertResponse create(ConcertRequest request) {
        Festival festival = validateConcert(request);
        Concert saved = concertRepository.save(concertMapper.toEntity(concertRepository.nextId(), request));
        return concertMapper.toResponse(saved, festival);
    }

    public ConcertResponse replace(Long id, ConcertRequest request) {
        getById(id);
        Festival festival = validateConcert(request, id);

        Concert saved = concertRepository.save(concertMapper.toEntity(id, request));
        return concertMapper.toResponse(saved, festival);
    }

    private Festival validateConcert(ConcertRequest request) {
        return validateConcert(request, null);
    }

    private Festival validateConcert(ConcertRequest request, Long excludeConcertId) {
        Festival festival = getFestivalById(request.festivalId());
        if (!request.endDateTime().isAfter(request.startDateTime())) {
            throw new InvalidConcertTimeException(
                    "La hora de fin (" + request.endDateTime() + ") debe ser posterior a la de inicio (" +request.startDateTime() + ")"
            );
        }
        if(request.startDateTime().isBefore(festival.startDateTime()) || request.endDateTime().isAfter(festival.endDateTime())) {
            throw new InvalidConcertTimeException(
                    "El horario del concierto no está dentro del horario del festival (" + festival.startDateTime() + " - " + festival.endDateTime() + ")"
            );
        }

        concertRepository.findByFestivalId(request.festivalId()).stream()
                .filter(c -> !c.id().equals(excludeConcertId))
                .filter(c -> request.stage() == c.stage())
                .filter(c -> request.startDateTime().isBefore(c.endDateTime()) && request.endDateTime().isAfter(c.startDateTime()))
                .findFirst()
                .ifPresent(concert -> {
                    throw new ConcertOverlapsException(concert.id());
                });

        return festival;
    }

    public void delete(Long id) {
        getById(id);
        concertRepository.deleteById(id);
    }

    /*
    public FestivalResponse replace(Long id, FestivalRequest request) {
        getFestival(id);
        if(festivalRepository.findByName(request.name()).filter(f -> !f.id().equals(id)).isPresent()) {
            throw new FestivalNameAlreadyExistsException(request.name());
        }
        return festivalMapper.toResponse(festivalRepository.save(festivalMapper.toEntity(id, request)));
    }
    * */


    public Concert getById(Long id) {
        return concertRepository.findById(id)
                .orElseThrow(() -> new ConcertNotFoundException(id));
    }

    public Festival getFestivalById(Long id) {
        return festivalRepository.findById(id)
                .orElseThrow(() -> new FestivalNotFoundException(id));
    }
}
