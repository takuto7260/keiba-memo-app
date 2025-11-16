package com.example.keiba_memo.repository;

import com.example.keiba_memo.entity.Race;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RaceRepository extends JpaRepository<Race, Long> {
    List<Race> findByNameContaining(String name);
    boolean existsByNameAndDate(String name, String date);
}
