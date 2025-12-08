package com.example.demo.DataAccess.Repository;

import com.example.demo.DataAccess.Entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    boolean existsByTitle(String title);

}
