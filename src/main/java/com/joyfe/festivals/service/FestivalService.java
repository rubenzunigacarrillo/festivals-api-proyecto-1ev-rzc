package com.joyfe.festivals.service;

import com.joyfe.festivals.dto.FestivalRequest;
import com.joyfe.festivals.dto.FestivalResponse;
import com.joyfe.festivals.dto.FestivalSummaryResponse;
import com.joyfe.festivals.exception.FestivalNameAlreadyExistsException;
import com.joyfe.festivals.exception.FestivalNotFoundException;
import com.joyfe.festivals.mapper.FestivalMapper;
import com.joyfe.festivals.model.Festival;
import com.joyfe.festivals.repository.FestivalRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FestivalService {

    private final FestivalRepository festivalRepository;
    private final FestivalMapper festivalMapper;

    public FestivalService(FestivalRepository festivalRepository, FestivalMapper festivalMapper) {
        this.festivalRepository = festivalRepository;
        this.festivalMapper = festivalMapper;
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
        // TODO: validate 0 concerts in festival

        festivalRepository.deleteById(id);
    }

    // TODO: return concerts of festival
//    public List<Concert> concertsOf(Long festivalId) {}

    private Festival getFestival(Long id) {
        return festivalRepository.findById(id)
                .orElseThrow(() -> new FestivalNotFoundException(id));
    }
}
