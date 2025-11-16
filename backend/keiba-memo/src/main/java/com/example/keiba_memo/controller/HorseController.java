package com.example.keiba_memo.controller;

import com.example.keiba_memo.entity.Horse;
import com.example.keiba_memo.repository.HorseRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/horses")
@CrossOrigin
public class HorseController {

    private final HorseRepository horseRepository;

    public HorseController(HorseRepository horseRepository) {
        this.horseRepository = horseRepository;
    }

    @GetMapping
    public List<Horse> getAllHorses() {
        return horseRepository.findAll();
    }

    @GetMapping("/search")
    public List<Horse> searchByName(@RequestParam String name) {
        return horseRepository.findByNameContaining(name);
    }

    @PostMapping
    public Horse createHorse(@RequestBody Horse horse) {
        return horseRepository.save(horse);
    }
}
