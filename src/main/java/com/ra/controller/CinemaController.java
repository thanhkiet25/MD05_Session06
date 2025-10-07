package com.ra.controller;


import com.ra.model.dto.CinemaDTO;
import com.ra.model.entity.Cinema;
import com.ra.service.CinemaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cinemas")
public class CinemaController {
    @Autowired
    private CinemaService cinemaService;
@GetMapping
    public ResponseEntity<List<Cinema>> findAll(){
    return new ResponseEntity<>(cinemaService.findAll(), HttpStatus.OK);
}
@PostMapping("/add")
    public ResponseEntity<?> addCinema(@RequestBody CinemaDTO cinemaDTO){
    Cinema newCinema= cinemaService.addCinema(cinemaDTO);
    if(newCinema != null){
        return new ResponseEntity<> (newCinema,HttpStatus.CREATED);
    }else{
        return new ResponseEntity<>("add cinema failed",HttpStatus.BAD_REQUEST);
    }
}
@PutMapping("/edit/{id}")
    public ResponseEntity<?> editCinema(@PathVariable Long id,@RequestBody CinemaDTO cinemaDTO){
    Cinema cinema = cinemaService.updateCinema(id,cinemaDTO);
    if(cinema != null){
        return new ResponseEntity<>(cinema,HttpStatus.OK);
    }else{
        return new ResponseEntity<>("edit cinema failed",HttpStatus.BAD_REQUEST);
    }
}
@DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCinema(@PathVariable Long id){
    boolean cinemaDeleted = cinemaService.deleteCinema(id);
    if(cinemaDeleted){
        return new ResponseEntity<> (HttpStatus.OK);
    }else{
        return new ResponseEntity<>("delete cinema failed",HttpStatus.BAD_REQUEST);
    }
}

}
