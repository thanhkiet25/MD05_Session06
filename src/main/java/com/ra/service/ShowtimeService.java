package com.ra.service;

import com.ra.model.dto.ShowtimeDTO;
import com.ra.model.entity.Showtime;

import java.util.List;

public interface ShowtimeService {
    List<Showtime>  findAll();

    Showtime add(ShowtimeDTO screenRoomDTO);

    Showtime findById(Long id);

    Showtime update(Long id,ShowtimeDTO showtimeDTO);

    boolean delete(Long id);

}
