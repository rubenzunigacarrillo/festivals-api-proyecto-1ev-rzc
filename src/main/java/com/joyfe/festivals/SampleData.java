package com.joyfe.festivals;

import com.joyfe.festivals.model.*;
import com.joyfe.festivals.repository.ConcertRepository;
import com.joyfe.festivals.repository.FestivalRepository;

import java.time.LocalDateTime;

public final class SampleData {

    private SampleData(){}

    public static void load(FestivalRepository festivals, ConcertRepository concerts) {
        // Long id, String name, String city, String country, FestivalGenre genre, LocalDateTime startDateTime, LocalDateTime endDateTime, double price
        festivals.save(new Festival(festivals.nextId(), "Mad Cool 2026", "Madrid", "Spain", FestivalGenre.ROCK, LocalDateTime.of(2026, 6, 8, 11, 0), LocalDateTime.of(2026, 6, 12, 3, 0), 80));
        festivals.save(new Festival(festivals.nextId(), "All Points East 2026", "London", "United Kingdom", FestivalGenre.INDIE, LocalDateTime.of(2026, 8, 21, 13, 0), LocalDateTime.of(2026, 8, 30, 23, 0), 95));
        festivals.save(new Festival(festivals.nextId(), "Winter Electronic Madrid", "Madrid", "Spain", FestivalGenre.ELECTRONIC, LocalDateTime.of(2026, 12, 20, 18, 0), LocalDateTime.of(2026, 12, 22, 6, 0), 65));
        festivals.save(new Festival(festivals.nextId(), "Primavera Sound 2027", "Barcelona", "Spain", FestivalGenre.MIXED, LocalDateTime.of(2027, 6, 3, 16, 0), LocalDateTime.of(2027, 6, 6, 6, 0), 265));
        festivals.save(new Festival(festivals.nextId(), "Resurrection Fest 2027", "Viveiro", "Spain", FestivalGenre.METAL, LocalDateTime.of(2027, 7, 1, 14, 0), LocalDateTime.of(2027, 7, 4, 3, 0), 189));
        festivals.save(new Festival(festivals.nextId(), "Tomorrowland 2027", "Boom", "Belgium", FestivalGenre.ELECTRONIC, LocalDateTime.of(2027, 7, 16, 12, 0), LocalDateTime.of(2027, 7, 18, 23, 59), 355));
        festivals.save(new Festival(festivals.nextId(), "Tomorrowland 2028", "Boom", "Belgium", FestivalGenre.ELECTRONIC, LocalDateTime.of(2028, 7, 16, 12, 0), LocalDateTime.of(2028, 7, 18, 23, 59), 375));
        // Long id, String artist, Long festivalId, FestivalStage stage, ConcertGenre genre, LocalDateTime startDateTime, LocalDateTime endDateTime
        // 1L - Mad Cool 2026 (Madrid)
        concerts.save(new Concert(concerts.nextId(), "Twenty One Pilots", 1L, FestivalStage.MAIN, ConcertGenre.OTHER, LocalDateTime.of(2026, 6, 12, 0, 20), LocalDateTime.of(2026, 6, 12, 2, 0)));
        concerts.save(new Concert(concerts.nextId(), "Foo Fighters", 1L, FestivalStage.MAIN, ConcertGenre.ROCK, LocalDateTime.of(2026, 6, 11, 21, 30), LocalDateTime.of(2026, 6, 11, 23, 45)));
        concerts.save(new Concert(concerts.nextId(), "Arde Bogotá", 1L, FestivalStage.SECONDARY, ConcertGenre.INDIE, LocalDateTime.of(2026, 6, 11, 22, 0), LocalDateTime.of(2026, 6, 11, 23, 15)));

        // 2L - All Points East 2026 (London)
        concerts.save(new Concert(concerts.nextId(), "Twenty One Pilots", 2L, FestivalStage.MAIN, ConcertGenre.OTHER, LocalDateTime.of(2026, 8, 30, 20, 0), LocalDateTime.of(2026, 8, 30, 22, 50)));
        concerts.save(new Concert(concerts.nextId(), "LCD Soundsystem", 2L, FestivalStage.MAIN, ConcertGenre.INDIE, LocalDateTime.of(2026, 8, 22, 20, 30), LocalDateTime.of(2026, 8, 22, 22, 30)));
        concerts.save(new Concert(concerts.nextId(), "Kaytranada", 2L, FestivalStage.TENT, ConcertGenre.ELECTRONIC, LocalDateTime.of(2026, 8, 22, 21, 0), LocalDateTime.of(2026, 8, 22, 22, 30)));

        // 3L - Winter Electronic Madrid
        concerts.save(new Concert(concerts.nextId(), "Charlotte de Witte", 3L, FestivalStage.MAIN, ConcertGenre.ELECTRONIC, LocalDateTime.of(2026, 12, 21, 21, 0), LocalDateTime.of(2026, 12, 21, 23, 30)));
        concerts.save(new Concert(concerts.nextId(), "Amelie Lens", 3L, FestivalStage.MAIN, ConcertGenre.ELECTRONIC, LocalDateTime.of(2026, 12, 21, 23, 30), LocalDateTime.of(2026, 12, 22, 2, 0)));
        concerts.save(new Concert(concerts.nextId(), "Óscar Mulero", 3L, FestivalStage.CLUB, ConcertGenre.ELECTRONIC, LocalDateTime.of(2026, 12, 21, 22, 0), LocalDateTime.of(2026, 12, 22, 1, 0)));

        // 4L - Primavera Sound 2027
        concerts.save(new Concert(concerts.nextId(), "Charli XCX", 4L, FestivalStage.MAIN, ConcertGenre.POP, LocalDateTime.of(2027, 6, 4, 23, 0), LocalDateTime.of(2027, 6, 5, 0, 30)));
        concerts.save(new Concert(concerts.nextId(), "Pulp", 4L, FestivalStage.SECONDARY, ConcertGenre.INDIE, LocalDateTime.of(2027, 6, 4, 21, 15), LocalDateTime.of(2027, 6, 4, 22, 45)));

        // 5L - Resurrection Fest 2027
        concerts.save(new Concert(concerts.nextId(), "Gojira", 5L, FestivalStage.MAIN, ConcertGenre.METAL, LocalDateTime.of(2027, 7, 2, 22, 30), LocalDateTime.of(2027, 7, 3, 0, 15)));
        concerts.save(new Concert(concerts.nextId(), "Turnstile", 5L, FestivalStage.SECONDARY, ConcertGenre.PUNK, LocalDateTime.of(2027, 7, 2, 21, 0), LocalDateTime.of(2027, 7, 2, 22, 15)));

        // 6L - Tomorrowland 2027
        concerts.save(new Concert(concerts.nextId(), "Martin Garrix", 6L, FestivalStage.MAIN, ConcertGenre.ELECTRONIC, LocalDateTime.of(2027, 7, 18, 22, 30), LocalDateTime.of(2027, 7, 18, 23, 50)));
        concerts.save(new Concert(concerts.nextId(), "Eric Prydz", 6L, FestivalStage.TENT, ConcertGenre.ELECTRONIC, LocalDateTime.of(2027, 7, 18, 21, 0), LocalDateTime.of(2027, 7, 18, 23, 0)));

    }
}
