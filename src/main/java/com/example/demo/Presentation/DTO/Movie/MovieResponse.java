package com.example.demo.Presentation.DTO.Movie;

import com.fasterxml.jackson.core.JsonToken;

import java.time.Instant;
import java.time.LocalDate;

public record MovieResponse(
        Long id,
        String title,
        String genre,
        int duration,
        String rating,
        LocalDate releaseDate,
        Instant updatedAt,
        long screeningCount
) {

}
