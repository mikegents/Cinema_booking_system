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
import java.util.ArrayList;
import java.util.List;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedDatabase(MovieRepository movieRepository, ScreeningRepository screeningRepository) {
        return args -> {
            screeningRepository.deleteAll();
            movieRepository.deleteAll();

            // ----------------------------------------
            // 10 MOVIES (PARENT DATA)
            // ----------------------------------------
            Movie m1 = Movie.builder().title("Dune: Part Two").genre("Sci-Fi").duration(166).rating("PG-13")
                    .releaseDate(LocalDate.of(2025, 11, 15)).build();

            Movie m2 = Movie.builder().title("Joker: Folie à Deux").genre("Drama").duration(138).rating("R")
                    .releaseDate(LocalDate.of(2024, 10, 10)).build();

            Movie m3 = Movie.builder().title("Avatar: The Seed of Eywa").genre("Sci-Fi").duration(175).rating("PG-13")
                    .releaseDate(LocalDate.of(2026, 5, 22)).build();

            Movie m4 = Movie.builder().title("Spider-Man: Beyond the Spider-Verse").genre("Animation").duration(142).rating("PG")
                    .releaseDate(LocalDate.of(2025, 3, 14)).build();

            Movie m5 = Movie.builder().title("The Matrix Reborn").genre("Action").duration(152).rating("R")
                    .releaseDate(LocalDate.of(2027, 7, 4)).build();

            Movie m6 = Movie.builder().title("Frozen III").genre("Animation").duration(118).rating("G")
                    .releaseDate(LocalDate.of(2026, 11, 22)).build();

            Movie m7 = Movie.builder().title("Mission Impossible: Ghost Protocol II").genre("Action").duration(160).rating("PG-13")
                    .releaseDate(LocalDate.of(2025, 9, 5)).build();

            Movie m8 = Movie.builder().title("John Wick: Chapter 5").genre("Action").duration(148).rating("R")
                    .releaseDate(LocalDate.of(2026, 2, 14)).build();

            Movie m9 = Movie.builder().title("Inside Out 3").genre("Animation").duration(120).rating("PG")
                    .releaseDate(LocalDate.of(2026, 6, 15)).build();

            Movie m10 = Movie.builder().title("The Last Horizon").genre("Drama").duration(134).rating("PG-13")
                    .releaseDate(LocalDate.of(2025, 12, 1)).build();

            movieRepository.saveAll(List.of(m1, m2, m3, m4, m5, m6, m7, m8, m9, m10));


            // ----------------------------------------
            // 50 SCREENINGS (CHILD DATA)
            // ----------------------------------------
            List<Movie> movies = List.of(m1, m2, m3, m4, m5, m6, m7, m8, m9, m10);
            List<Screening> screenings = new ArrayList<>();

            int screeningCount = 0;

            for (Movie movie : movies) {
                for (int i = 0; i < 5; i++) { // 5 screenings each = 50 total
                    screenings.add(
                            Screening.builder()
                                    .startTime(LocalDateTime.of(
                                            2025,                         // Year for consistent demo
                                            (i % 5) + 1,                  // Months 1–5
                                            ((i + 1) * 3),                // Day: 3, 6, 9, 12, 15
                                            14 + i * 2,                   // Times: 14:00, 16:00, 18:00, 20:00, 22:00
                                            0
                                    ))
                                    .screenNumber((i % 5) + 1)
                                    .availableSeats(20 + (i * 5))       // 20, 25, 30, 35, 40
                                    .price(10.00 + (i * 1.50))          // 10.00 → 16.00
                                    .movie(movie)
                                    .build()
                    );
                    screeningCount++;
                }
            }

            screeningRepository.saveAll(screenings);

            System.out.println("----------------------------------------------------");
            System.out.println("  ✅ Database seeded with:");
            System.out.println("     • 10 Movies");
            System.out.println("     • 50 Screenings");
            System.out.println("----------------------------------------------------");
        };
    }
}
