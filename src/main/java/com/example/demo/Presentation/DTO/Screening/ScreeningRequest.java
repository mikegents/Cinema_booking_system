package com.example.demo.Presentation.DTO.Screening;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record ScreeningRequest(
        @NotNull Long movieId,
        @NotNull LocalDateTime startTime,
        @Positive int screenNumber,
        @Positive int availableSeats,
        @Positive double price
        ) {


}
