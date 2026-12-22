package com.joyfe.festivals.service;

import com.joyfe.festivals.dto.*;
import com.joyfe.festivals.exception.FestivalHasConcertsException;
import com.joyfe.festivals.exception.FestivalNameAlreadyExistsException;
import com.joyfe.festivals.exception.FestivalNotFoundException;
import com.joyfe.festivals.mapper.ConcertMapper;
import com.joyfe.festivals.mapper.FestivalMapper;
import com.joyfe.festivals.model.Concert;
import com.joyfe.festivals.model.ConcertGenre;
import com.joyfe.festivals.model.Festival;
import com.joyfe.festivals.model.FestivalStage;
import com.joyfe.festivals.repository.ConcertRepository;
import com.joyfe.festivals.repository.FestivalRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class FestivalService {

    private final FestivalRepository festivalRepository;
    private final FestivalMapper festivalMapper;
    private final ConcertRepository concertRepository;
    private final ConcertMapper concertMapper;

    public FestivalService(FestivalRepository festivalRepository, FestivalMapper festivalMapper, ConcertRepository concertRepository, ConcertMapper concertMapper) {
        this.festivalRepository = festivalRepository;
        this.festivalMapper = festivalMapper;
        this.concertRepository = concertRepository;
        this.concertMapper = concertMapper;
    }

    public List<FestivalSummaryResponse> findAll(String country) {
        return festivalRepository.findAll().stream()
                .filter(f -> country == null || f.country().equalsIgnoreCase(country))
                .map(festivalMapper::toSummary)
                .toList();
    }

    public FestivalResponse findById(Long id) {
        return festivalMapper.toResponse(getFestival(id));
    }

    public FestivalResponse create(FestivalRequest request) {
        if (festivalRepository.findByName(request.name()).isPresent()) {
            throw new FestivalNameAlreadyExistsException(request.name());
        }
        Festival saved = festivalRepository.save(festivalMapper.toEntity(festivalRepository.nextId(), request));
        return festivalMapper.toResponse(saved);
    }

    public FestivalResponse replace(Long id, FestivalRequest request) {
        getFestival(id);
        if(festivalRepository.findByName(request.name()).filter(f -> !f.id().equals(id)).isPresent()) {
            throw new FestivalNameAlreadyExistsException(request.name());
        }
        return festivalMapper.toResponse(festivalRepository.save(festivalMapper.toEntity(id, request)));
    }

    public void delete(Long id) {
        getFestival(id);
        if(!concertRepository.findByFestivalId(id).isEmpty()) {
            throw new FestivalHasConcertsException(id);
        }

        festivalRepository.deleteById(id);
    }

    public List<ConcertResponse> concertsOf(Long festivalId) {
        Festival festival = getFestival(festivalId);
        return concertRepository.findByFestivalId(festivalId).stream()
                .map(concert -> concertMapper.toResponse(concert, festival))
                .toList();
    }

    public FestivalStatsResponse getStats(Long festivalId) {
        Festival festival = getFestival(festivalId);
        List<Concert> concerts = concertRepository.findByFestivalId(festivalId);

        Map<FestivalStage, Long> concertsByStage = concerts.stream()
                .collect(Collectors.groupingBy(Concert::stage, Collectors.counting()));
        Map<ConcertGenre, Long> concertsByGenre = concerts.stream()
                .collect(Collectors.groupingBy(Concert::genre, Collectors.counting()));

        return festivalMapper.toStatistics(festival, concerts.size(), concertsByStage, concertsByGenre);
    }

    private Festival getFestival(Long id) {
        return festivalRepository.findById(id)
                .orElseThrow(() -> new FestivalNotFoundException(id));
    }
}
