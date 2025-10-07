package com.ra.service.imp;

import com.ra.model.dto.ShowtimeDTO;
import com.ra.model.entity.Showtime;
import com.ra.repository.ShowtimeRepository;
import com.ra.service.MovieService;
import com.ra.service.ScreenRoomService;
import com.ra.service.ShowtimeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShowtimeServiceImp implements ShowtimeService {
    @Autowired
    private ShowtimeRepository showtimeRepository;
    @Autowired
    private MovieService movieService;
    @Autowired
    private ScreenRoomService screenRoomService;

    @Override
    public List<Showtime> findAll() {
        return showtimeRepository.findAll();
    }

    @Override
    public Showtime add(ShowtimeDTO screenRoomDTO) {
        try{
            return showtimeRepository.save(ConvertShowtimeDTOtoShowtime(screenRoomDTO));
        }catch(Exception e){
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public Showtime findById(Long id) {
        return showtimeRepository.findById(id).orElseThrow(()->new RuntimeException("showtime not found"));
    }

    @Override
    public Showtime update(Long id, ShowtimeDTO showtimeDTO) {
        Showtime showtime = findById(id);
        if (showtime!=null){
            Showtime newShowtime = ConvertShowtimeDTOtoShowtime(showtimeDTO);
            newShowtime.setId(id);
            try{
                return showtimeRepository.save(newShowtime);
            }catch(Exception e){
                e.printStackTrace();
                return null;
            }
        }else{
            return null;
        }
    }

    @Override
    public boolean delete(Long id) {
        Showtime deleteshowtime = findById(id);
        if (deleteshowtime!=null){
            try{
                showtimeRepository.delete(deleteshowtime);
                return true;
            }catch(Exception e){
                e.printStackTrace();
                return false;
            }
        }else{
            return false;
        }
    }
    public Showtime ConvertShowtimeDTOtoShowtime(ShowtimeDTO showtimeDTO){
        return Showtime
                .builder()
                .movie(movieService.findById(showtimeDTO.getMovieId()))
                .screenRoom(screenRoomService.findById(showtimeDTO.getScreenRoomId()))
                .showtime(showtimeDTO.getTime())
                .build();
    }
}
