package com.joyfe.festivals.repository;

import com.joyfe.festivals.model.Festival;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryFestivalRepository implements FestivalRepository {

    private final AtomicLong sequence = new AtomicLong();
    private final Map<Long, Festival> festivals = new ConcurrentHashMap<>();

    @Override
    public Long nextId() {
        return sequence.incrementAndGet();
    }

    @Override
    public Optional<Festival> findByName(String name) {
        return festivals.values().stream()
                .filter(f -> f.name().equalsIgnoreCase(name))
                .findFirst();
    }

    @Override
    public Festival save(Festival festival) {
        return festivals.put(festival.id(), festival);
    }

    @Override
    public Optional<Festival> findById(Long id) {
        return Optional.ofNullable(festivals.get(id));
    }

    @Override
    public List<Festival> findAll() {
        return festivals.values().stream()
                .sorted(Comparator.comparing(Festival::id))
                .toList();
    }

    @Override
    public boolean deleteById(Long id) {
        return festivals.remove(id) != null;
    }

    @Override
    public int count() {
        return festivals.size();
    }
}
