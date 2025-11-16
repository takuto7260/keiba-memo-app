package com.example.keiba_memo.repository;

import com.example.keiba_memo.entity.Horse;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface HorseRepository extends JpaRepository<Horse, Long> {
    List<Horse> findByNameContaining(String name);
}
