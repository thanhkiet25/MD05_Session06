package com.ra.service;

import com.ra.model.dto.ScreenRoomDTO;
import com.ra.model.entity.ScreenRoom;

import java.util.List;

public interface ScreenRoomService {
    List<ScreenRoom> findAll();

    ScreenRoom add(ScreenRoomDTO screenRoomDTO);

    ScreenRoom findById(Long id);

    ScreenRoom update(Long id, ScreenRoomDTO screenRoomDTO );

    boolean deleteById(Long id);
}
