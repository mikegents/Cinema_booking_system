package com.example.demo.Presentation.DTO.Screening;

import java.time.LocalDate;

public record MovieSummary(
        long id,
        String title,
        String genre,
        int duration,
        String rating,
        LocalDate releaseDate
) {


}
