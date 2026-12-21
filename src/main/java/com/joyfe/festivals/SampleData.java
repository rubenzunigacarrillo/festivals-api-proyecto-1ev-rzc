package com.joyfe.festivals;

import com.joyfe.festivals.model.Festival;
import com.joyfe.festivals.model.FestivalGenre;
import com.joyfe.festivals.repository.FestivalRepository;

import java.time.LocalDateTime;

public final class SampleData {

    private SampleData(){}

    public static void load(FestivalRepository festivals) {
        // Long id, String name, String city, String country, FestivalGenre genre, LocalDateTime startDateTime, LocalDateTime endDateTime, double price
        festivals.save(new Festival(festivals.nextId(), "Mad Cool 2026", "Madrid", "Spain", FestivalGenre.ROCK, LocalDateTime.of(2026, 6, 8, 11, 0), LocalDateTime.of(2026, 6, 12, 3, 0), 80));
        festivals.save(new Festival(festivals.nextId(), "All Points East 2026", "London", "United Kingdom", FestivalGenre.INDIE, LocalDateTime.of(2026, 8, 21, 13, 0), LocalDateTime.of(2026, 8, 30, 23, 0), 95));
        festivals.save(new Festival(festivals.nextId(), "Winter Electronic Madrid", "Madrid", "Spain", FestivalGenre.ELECTRONIC, LocalDateTime.of(2026, 12, 20, 18, 0), LocalDateTime.of(2026, 12, 22, 6, 0), 65));
        festivals.save(new Festival(festivals.nextId(), "Primavera Sound 2027", "Barcelona", "Spain", FestivalGenre.MIXED, LocalDateTime.of(2027, 6, 3, 16, 0), LocalDateTime.of(2027, 6, 6, 6, 0), 265));
        festivals.save(new Festival(festivals.nextId(), "Resurrection Fest 2027", "Viveiro", "Spain", FestivalGenre.METAL, LocalDateTime.of(2027, 7, 1, 14, 0), LocalDateTime.of(2027, 7, 4, 3, 0), 189));
        festivals.save(new Festival(festivals.nextId(), "Tomorrowland 2027", "Boom", "Belgium", FestivalGenre.ELECTRONIC, LocalDateTime.of(2027, 7, 16, 12, 0), LocalDateTime.of(2027, 7, 18, 23, 59), 355));
    }
}
