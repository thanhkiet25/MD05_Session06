package com.ra.service.imp;

import com.ra.model.dto.CinemaDTO;
import com.ra.model.entity.Cinema;
import com.ra.repository.CinemaRepository;
import com.ra.service.CinemaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CinemaServiceImp implements CinemaService {
    @Autowired
    private CinemaRepository  cinemaRepository;
    @Override
    public List<Cinema> findAll() {
           return  cinemaRepository.findAll();
    }

    @Override
    public Cinema addCinema(CinemaDTO cinemaDTO) {
        try{
           return cinemaRepository.save(ConvertCinemaDTOtoCinema( cinemaDTO));
        }catch(Exception e){
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public Cinema findById(Long id) {
        try{
            return cinemaRepository.findById(id).orElseThrow(()->new RuntimeException("Cinema Not Found"));
        }catch(Exception e){
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public Cinema updateCinema(Long id,CinemaDTO cinemaDTO) {
        Cinema cinema = findById(id);
        if(cinema != null) {
           Cinema newCinema = ConvertCinemaDTOtoCinema(cinemaDTO);
           newCinema.setId(id);
           try{
               return cinemaRepository.save(newCinema);
        }catch(Exception e){
            e.printStackTrace();
            return null;
        }
        }else{
            return null;
        }
    }

    @Override
    public Boolean deleteCinema(Long id) {
        Cinema cinema = findById(id);
        if(cinema != null) {
        try{
             cinemaRepository.delete(cinema);
             return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        }else{
            return false;
        }

    }
    public Cinema ConvertCinemaDTOtoCinema(CinemaDTO cinemaDTO) {
        return Cinema
                .builder()
                .name(cinemaDTO.getName())
                .location(cinemaDTO.getLocation())
                .capacity(cinemaDTO.getCapacity())
                .build();
    }
}
