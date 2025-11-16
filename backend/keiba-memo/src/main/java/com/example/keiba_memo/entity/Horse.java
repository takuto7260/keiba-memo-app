package com.example.keiba_memo.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Horse {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String trainer;
    private String memo;

    @ManyToOne
    @JoinColumn(name = "race_id")
    private Race race;
}
