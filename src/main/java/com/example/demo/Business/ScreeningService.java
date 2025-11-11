package com.example.demo.Business;

import com.example.demo.DataAccess.Entity.Movie;
import com.example.demo.DataAccess.Entity.Screening;
import com.example.demo.DataAccess.Repository.MovieRepository;
import com.example.demo.DataAccess.Repository.ScreeningRepository;
import com.example.demo.Presentation.DTO.Screening.ScreeningRequest;
import com.example.demo.Presentation.DTO.Screening.ScreeningResponse;
import com.example.demo.Presentation.Mapper.ScreeningMapper;
import com.example.demo.Utilities.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class ScreeningService {

    private final ScreeningRepository screeningRepository;
    private final MovieRepository movieRepository;

    public ScreeningService(ScreeningRepository screeningRepository, MovieRepository movieRepository) {
        this.screeningRepository = screeningRepository;
        this.movieRepository = movieRepository;
    }

    @Transactional(readOnly = true)
    public List<ScreeningResponse> getAll() {
        return screeningRepository.findAll()
                .stream()
                .map(ScreeningMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ScreeningResponse getById(Long id) {
        Screening screening = screeningRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Screening not found with id: " + id));
        return ScreeningMapper.toResponse(screening);
    }

    @Transactional
    public ScreeningResponse create(ScreeningRequest req) {
        Movie movie = movieRepository.findById(req.movieId())
                .orElseThrow(() -> new NotFoundException("Movie not found with id: " + req.movieId()));

        Screening screening = ScreeningMapper.toEntity(req, movie);
        screeningRepository.save(screening);
        return ScreeningMapper.toResponse(screening);
    }

    @Transactional
    public void delete(Long id) {
        Screening screening = screeningRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Screening not found with id: " + id));
        screeningRepository.delete(screening);
    }

    @Transactional(readOnly = true)
    public List<ScreeningResponse> getByMovieId(Long movieId) {
        // Check that movie exists
        movieRepository.findById(movieId)
                .orElseThrow(() -> new NotFoundException("Movie not found with id: " + movieId));

        return screeningRepository.findAll().stream()
                .filter(s -> s.getMovie().getId() == movieId)
                .map(ScreeningMapper::toResponse)
                .toList();
    }
}
