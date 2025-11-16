package com.example.keiba_memo.controller;

import com.example.keiba_memo.entity.Race;
import com.example.keiba_memo.repository.RaceRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/races")
@CrossOrigin
public class RaceController {

    private final RaceRepository raceRepository;

    public RaceController(RaceRepository raceRepository) {
        this.raceRepository = raceRepository;
    }

    @GetMapping
    public List<Race> getAllRaces() {
        return raceRepository.findAll();
    }

    @GetMapping("/search")
    public List<Race> search(@RequestParam String name) {
        return raceRepository.findByNameContaining(name);
    }

    @PostMapping
    public Race createRace(@RequestBody Race race) {
        return raceRepository.save(race);
    }
}
