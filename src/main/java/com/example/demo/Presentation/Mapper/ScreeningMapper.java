package com.example.demo.Presentation.Mapper;

import com.example.demo.DataAccess.Entity.Movie;
import com.example.demo.DataAccess.Entity.Screening;
import com.example.demo.Presentation.DTO.Screening.MovieSummary;
import com.example.demo.Presentation.DTO.Screening.ScreeningRequest;
import com.example.demo.Presentation.DTO.Screening.ScreeningResponse;
import org.hibernate.tool.schema.spi.SchemaCreator;

public final class ScreeningMapper {
    private ScreeningMapper() {
    }

    public static Screening toEntity(ScreeningRequest req, Movie movie) {
        return Screening.builder()
                .startTime(req.startTime())
                .screenNumber(req.screenNumber())
                .availableSeats(req.availableSeats())
                .price(req.price())
                .movie(movie)
                .build();
    }

    public static ScreeningResponse toResponse(Screening screening) {
        Movie m = screening.getMovie();
        MovieSummary movieDto = (m == null) ? null : new MovieSummary(
                m.getId(),
                m.getTitle(),
                m.getGenre(),
                m.getDuration(),
                m.getRating(),
                m.getReleaseDate()
        );
        return new ScreeningResponse(
                screening.getId(),
                screening.getStartTime(),
                screening.getScreenNumber(),
                screening.getAvailableSeats(),
                screening.getPrice(),
                movieDto
        );
    }
}
