package com.joyfe.festivals;

import com.joyfe.festivals.repository.ConcertRepository;
import com.joyfe.festivals.repository.FestivalRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements ApplicationRunner {
    private final FestivalRepository festivalRepository;
    private final ConcertRepository concertRepository;

    public DataLoader(FestivalRepository festivalRepository, ConcertRepository concertRepository) {
        this.festivalRepository = festivalRepository;
        this.concertRepository = concertRepository;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        SampleData.load(festivalRepository, concertRepository);
    }
}
