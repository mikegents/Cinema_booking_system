package com.example.demo.Presentation.Controller;

import com.example.demo.Business.MovieService;
import com.example.demo.Presentation.DTO.Movie.MovieRequest;
import com.example.demo.Presentation.DTO.Movie.MovieResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/movies")
@CrossOrigin(origins = "*")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    // 🔹 GET all movies
    @GetMapping
    public ResponseEntity<List<MovieResponse>> getAll() {
        return ResponseEntity.ok(movieService.getAll());
    }

    // 🔹 GET movie by ID
    @GetMapping("/{id}")
    public ResponseEntity<MovieResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(movieService.getById(id));
    }

    // 🔹 POST create movie
    @PostMapping
    public ResponseEntity<MovieResponse> create(@Valid @RequestBody MovieRequest req) {
        MovieResponse created = movieService.create(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // 🔹 PUT update movie
    @PutMapping("/{id}")
    public ResponseEntity<MovieResponse> update(@PathVariable Long id, @Valid @RequestBody MovieRequest req) {
        return ResponseEntity.ok(movieService.update(id, req));
    }

    // 🔹 DELETE movie
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        movieService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
