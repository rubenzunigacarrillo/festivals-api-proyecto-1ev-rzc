package com.joyfe.festivals.repository;

import com.joyfe.festivals.model.Festival;

import java.util.Optional;

public interface FestivalRepository extends Repository<Festival, Long> {
    Long nextId();
    Optional<Festival> findByName(String name);
}
