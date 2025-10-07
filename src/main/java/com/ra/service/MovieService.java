package com.ra.service;

import com.ra.model.dto.MovieDTO;
import com.ra.model.entity.Movie;

import java.util.List;

public interface MovieService {
    List<Movie> findAll();

    Movie addMovie(MovieDTO movieDTO);

    Movie findById(Long id);

    Movie updateMovie(Long id,MovieDTO movieDTO);

  boolean deleteMovie(Long id);

}
