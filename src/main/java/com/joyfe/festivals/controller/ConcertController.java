package com.joyfe.festivals.controller;

import com.joyfe.festivals.dto.ConcertRequest;
import com.joyfe.festivals.dto.ConcertResponse;
import com.joyfe.festivals.model.FestivalStage;
import com.joyfe.festivals.service.ConcertService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/concerts")
public class ConcertController {

    private final ConcertService concertService;

    public ConcertController(ConcertService concertService) {
        this.concertService = concertService;
    }

    @GetMapping
    public List<ConcertResponse> findAll(
            @RequestParam(required = false) FestivalStage stage,
            @RequestParam(required = false) Long festivalId
            ) {
        return concertService.findAll(stage, festivalId);
    }

    @PostMapping
    public ResponseEntity<ConcertResponse> create(@RequestBody ConcertRequest request) {
        ConcertResponse created = concertService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @GetMapping("/{id}")
    public ConcertResponse findById(@PathVariable Long id) {
        return concertService.findById(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        concertService.delete(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ConcertResponse> replace(@PathVariable Long id, @RequestBody ConcertRequest request) {
        return ResponseEntity.ok(concertService.replace(id, request));
    }

}
