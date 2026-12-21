package com.joyfe.festivals.repository;

import com.joyfe.festivals.model.Festival;

public interface FestivalRepository extends Repository<Festival, Long> {
    Long nextId();
}
