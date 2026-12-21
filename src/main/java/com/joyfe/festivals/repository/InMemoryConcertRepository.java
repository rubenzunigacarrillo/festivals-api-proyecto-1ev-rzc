package com.joyfe.festivals.repository;

import com.joyfe.festivals.model.Concert;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryConcertRepository implements ConcertRepository {

    private final AtomicLong sequence = new AtomicLong();
    private final Map<Long, Concert> concerts = new ConcurrentHashMap<>();

    @Override
    public Long nextId() {
        return sequence.incrementAndGet();
    }

    @Override
    public List<Concert> findByFestivalId(Long id) {
        return concerts.values().stream()
                .filter(c -> c.festivalId().equals(id))
                .toList();
    }

    @Override
    public Concert save(Concert concert) {
        concerts.put(concert.id(), concert);
        return concert;
    }

    @Override
    public Optional<Concert> findById(Long id) {
        return Optional.ofNullable(concerts.get(id));
    }

    @Override
    public List<Concert> findAll() {
        return concerts.values().stream()
                .sorted(Comparator.comparing(Concert::id))
                .toList();
    }

    @Override
    public boolean deleteById(Long id) {
        return concerts.remove(id) != null;
    }

    @Override
    public int count() {
        return concerts.size();
    }
}
