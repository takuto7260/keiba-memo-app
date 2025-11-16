package com.example.keiba_memo.controller;

import com.example.keiba_memo.entity.Race;
import com.example.keiba_memo.repository.RaceRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;
import java.util.*;

@RestController
@RequestMapping("/api/import")
@CrossOrigin
public class RaceImportController {

    private final RaceRepository raceRepository;
    private final RestTemplate restTemplate = new RestTemplate();

    public RaceImportController(RaceRepository raceRepository) {
        this.raceRepository = raceRepository;
    }

    @PostMapping("/races")
    public String importRaces(@RequestParam String date) {
        String url = "https://keiba-api.vercel.app/races?date=" + date;
        ResponseEntity<List> response = restTemplate.getForEntity(url, List.class);
        List<Map<String, Object>> races = response.getBody();

        int count = 0;
        for (Map<String, Object> r : races) {
            String name = (String) r.get("name");
            String course = (String) r.get("course");

            if (!raceRepository.existsByNameAndDate(name, date)) {
                Race race = new Race();
                race.setName(name);
                race.setDate(date);
                race.setCourse(course);
                raceRepository.save(race);
                count++;
            }
        }
        return count + "件のレースを登録しました。";
    }
}
