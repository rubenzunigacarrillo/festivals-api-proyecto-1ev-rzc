package com.joyfe.festivals.repository;

import com.joyfe.festivals.model.Concert;

import java.util.List;

public interface ConcertRepository extends Repository<Concert, Long> {
    Long nextId();
    List<Concert> findByFestivalId(Long id);
}
