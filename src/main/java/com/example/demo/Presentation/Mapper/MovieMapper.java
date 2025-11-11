package com.example.demo.Presentation.Mapper;

import com.example.demo.DataAccess.Entity.Movie;
import com.example.demo.Presentation.DTO.Movie.MovieRequest;
import com.example.demo.Presentation.DTO.Movie.MovieResponse;

public final class MovieMapper {
    private MovieMapper() {
    }

    public static Movie toEntity(MovieRequest req) {
        return Movie.builder()
                .title(req.title())
                .genre(req.genre())
                .duration(req.duration())
                .rating(req.rating())
                .releaseDate(req.ReleaseDate())
                .build();
    }

    public static MovieResponse toResponse(Movie movie) {
        long count = movie.getScreenings() == null ? 0 : movie.getScreenings().size();
        return new MovieResponse(
                movie.getId(),
                movie.getTitle(),
                movie.getGenre(),
                movie.getDuration(),
                movie.getRating(),
                movie.getReleaseDate(),
                movie.getUpdatedAt(),
                count
        );
    }
}
