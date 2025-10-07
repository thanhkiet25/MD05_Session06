package com.ra.service;

import com.ra.model.dto.CinemaDTO;
import com.ra.model.entity.Cinema;

import java.util.List;

public interface CinemaService {
    List<Cinema> findAll();

    Cinema addCinema(CinemaDTO cinemaDTO);

    Cinema findById(Long id);

    Cinema updateCinema(Long id ,CinemaDTO cinemaDTO);

    Boolean deleteCinema(Long id);
}
