package com.example.demo.Presentation.Controller;

import com.example.demo.Business.ScreeningService;
import com.example.demo.Presentation.DTO.Screening.ScreeningRequest;
import com.example.demo.Presentation.DTO.Screening.ScreeningResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/screenings")
@CrossOrigin(origins = "*")
public class ScreeningController {

    private final ScreeningService screeningService;

    public ScreeningController(ScreeningService screeningService) {
        this.screeningService = screeningService;
    }

    // 🔹 GET all screenings
    @GetMapping
    public ResponseEntity<List<ScreeningResponse>> getAll() {
        return ResponseEntity.ok(screeningService.getAll());
    }

    // 🔹 GET one screening by ID
    @GetMapping("/{id}")
    public ResponseEntity<ScreeningResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(screeningService.getById(id));
    }

    // 🔹 POST create screening
    @PostMapping
    public ResponseEntity<ScreeningResponse> create(@Valid @RequestBody ScreeningRequest req) {
        ScreeningResponse created = screeningService.create(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // 🔹 DELETE screening
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        screeningService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // 🔹 GET screenings by movie ID
    @GetMapping("/movie/{movieId}")
    public ResponseEntity<List<ScreeningResponse>> getByMovie(@PathVariable Long movieId) {
        return ResponseEntity.ok(screeningService.getByMovieId(movieId));
    }
}
