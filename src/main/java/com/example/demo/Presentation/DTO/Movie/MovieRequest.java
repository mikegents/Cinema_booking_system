package com.example.demo.Presentation.DTO.Movie;

import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.util.Date;

public record MovieRequest(
        @NotBlank @Size(max=80) String title,
        @NotBlank @Size(max=80) String genre,
        @Positive int duration,
        @NotBlank @Size(max=80) String rating,
        @NotNull LocalDate releaseDate
) {
}
