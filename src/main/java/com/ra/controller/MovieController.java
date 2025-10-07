package com.ra.controller;

import com.ra.model.dto.MovieDTO;
import com.ra.model.entity.Movie;
import com.ra.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {
    @Autowired
    private MovieService movieService;
    @GetMapping
   public ResponseEntity<List<Movie>> findAll() {
        return new ResponseEntity<>(movieService.findAll(), HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody MovieDTO movieDTO) {
        Movie newMovie = movieService.addMovie(movieDTO);
        if (newMovie != null) {
            return new ResponseEntity<>(newMovie, HttpStatus.CREATED);
        }else{
            return new ResponseEntity<>("add movie failed", HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/edit/{id}")
    public ResponseEntity<?> edit(@PathVariable Long id,@RequestBody MovieDTO movieDTO) {
        Movie update = movieService.updateMovie(id, movieDTO);
        if (update != null) {
            return new ResponseEntity<>(update, HttpStatus.OK);
        }else{
            return new ResponseEntity<>("edit movie failed", HttpStatus.BAD_REQUEST);
        }
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        boolean exist =movieService.deleteMovie(id);
        if (exist) {
            return new ResponseEntity<>(HttpStatus.OK);
        }else{
            return new ResponseEntity<>("delete movie failed", HttpStatus.BAD_REQUEST);
        }
    }
}
