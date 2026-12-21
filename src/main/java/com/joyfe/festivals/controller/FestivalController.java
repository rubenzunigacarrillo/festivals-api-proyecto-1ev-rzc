package com.joyfe.festivals.controller;

import com.joyfe.festivals.dto.ConcertResponse;
import com.joyfe.festivals.dto.FestivalRequest;
import com.joyfe.festivals.dto.FestivalResponse;
import com.joyfe.festivals.dto.FestivalSummaryResponse;
import com.joyfe.festivals.service.FestivalService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/festivals")
public class FestivalController {

    private final FestivalService festivalService;

    public FestivalController(FestivalService festivalService) {
        this.festivalService = festivalService;
    }

    @GetMapping
    public List<FestivalSummaryResponse> findAll(@RequestParam(required = false) String country) {
        return festivalService.findAll(country);
    }

    @GetMapping("/{id}")
    public FestivalResponse findById(@PathVariable Long id) {
        return festivalService.findById(id);
    }

    @PostMapping
    public ResponseEntity<FestivalResponse> create(@RequestBody FestivalRequest request) {
        FestivalResponse created = festivalService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FestivalResponse> replace(@PathVariable Long id, @RequestBody FestivalRequest request) {
        return ResponseEntity.ok(festivalService.replace(id, request));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        festivalService.delete(id);
    }

    @GetMapping("/{id}/concerts")
    public List<ConcertResponse> getConcerts(@PathVariable Long id) {
        return festivalService.concertsOf(id);
    }

}
