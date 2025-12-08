package com.example.demo.Business;

import com.example.demo.DataAccess.Entity.Movie;
import com.example.demo.DataAccess.Repository.MovieRepository;
import com.example.demo.Presentation.DTO.Movie.MovieRequest;
import com.example.demo.Presentation.DTO.Movie.MovieResponse;
import com.example.demo.Presentation.Mapper.MovieMapper;
import com.example.demo.Utilities.DuplicateResourceException;
import com.example.demo.Utilities.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class MovieService {

    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    @Transactional(readOnly = true)
    public List<MovieResponse> getAll() {
        return movieRepository.findAll()
                .stream()
                .map(MovieMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public MovieResponse getById(Long id) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Movie not found with id: " + id));
        return MovieMapper.toResponse(movie);
    }

    @Transactional
    public MovieResponse create(MovieRequest req) {

        // Check if a movie with the same title exists
        if (movieRepository.existsByTitle(req.title())) {
            throw new DuplicateResourceException("A movie with title '" + req.title() + "' already exists.");
        }

        Movie movie = MovieMapper.toEntity(req);
        movieRepository.save(movie);
        return MovieMapper.toResponse(movie);
    }

    @Transactional
    public MovieResponse update(Long id, MovieRequest req) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Movie not found with id: " + id));

        movie.setTitle(req.title());
        movie.setGenre(req.genre());
        movie.setDuration(req.duration());
        movie.setRating(req.rating());
        movie.setReleaseDate(req.releaseDate());

        movieRepository.save(movie);
        return MovieMapper.toResponse(movie);
    }

    @Transactional
    public void delete(Long id) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Movie not found with id: " + id));
        movieRepository.delete(movie);
    }
}
