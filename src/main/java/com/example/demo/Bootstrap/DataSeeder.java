package com.example.demo.Bootstrap;

import com.example.demo.DataAccess.Entity.Movie;
import com.example.demo.DataAccess.Entity.Screening;
import com.example.demo.DataAccess.Repository.MovieRepository;
import com.example.demo.DataAccess.Repository.ScreeningRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedDatabase(MovieRepository movieRepository, ScreeningRepository screeningRepository) {
        return args -> {
            // Clear tables first (optional for H2 demo)
            screeningRepository.deleteAll();
            movieRepository.deleteAll();

            // Create movies
            Movie dune = Movie.builder()
                    .title("Dune: Part Two")
                    .genre("Sci-Fi")
                    .duration(166)
                    .rating("PG-13")
                    .releaseDate(LocalDate.of(2025, 11, 15))
                    .build();

            Movie joker = Movie.builder()
                    .title("Joker: Folie à Deux")
                    .genre("Drama")
                    .duration(138)
                    .rating("R")
                    .releaseDate(LocalDate.of(2024, 10, 10))
                    .build();

            movieRepository.save(dune);
            movieRepository.save(joker);

            // Add screenings linked to movies
            screeningRepository.save(Screening.builder()
                    .startTime(LocalDateTime.of(2025, 11, 16, 19, 0))
                    .screenNumber(1)
                    .availableSeats(45)
                    .price(12.50)
                    .movie(dune)
                    .build());

            screeningRepository.save(Screening.builder()
                    .startTime(LocalDateTime.of(2025, 11, 16, 21, 30))
                    .screenNumber(2)
                    .availableSeats(30)
                    .price(12.50)
                    .movie(dune)
                    .build());

            screeningRepository.save(Screening.builder()
                    .startTime(LocalDateTime.of(2025, 11, 17, 20, 0))
                    .screenNumber(3)
                    .availableSeats(40)
                    .price(10.00)
                    .movie(joker)
                    .build());

            System.out.println("✅ Database seeded successfully!");
        };
    }
}
