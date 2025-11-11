package com.example.demo.Presentation.DTO.Screening;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record ScreeningResponse(
        Long id,
        LocalDateTime startTime,
        int screenNumber,
        int availableSeats,
        double price,
        MovieSummary movie
) {

}
