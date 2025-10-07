package com.ra.controller;

import com.ra.model.dto.ScreenRoomDTO;
import com.ra.model.dto.ShowtimeDTO;
import com.ra.model.entity.Showtime;
import com.ra.service.ShowtimeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/showtimes")
public class ShowtimeController {
    @Autowired
    private ShowtimeService showtimeService;
    @GetMapping
    public ResponseEntity<List<Showtime>> findAll(){
        return new ResponseEntity<>(showtimeService.findAll(), HttpStatus.OK);
    }
  @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody ShowtimeDTO showtimeDTO){
        Showtime newShowtime = showtimeService.add(showtimeDTO);
        if (newShowtime != null){
            return new ResponseEntity<>("success", HttpStatus.CREATED);
        }else{
            return new ResponseEntity<>("fail", HttpStatus.BAD_REQUEST);
        }
  }
  @PutMapping("/edit/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody ShowtimeDTO showtimeDTO){
        Showtime showtime = showtimeService.update(id,showtimeDTO);
        if (showtime!= null){
            return new ResponseEntity<>("success", HttpStatus.OK);
        }else{
            return new ResponseEntity<>("fail", HttpStatus.BAD_REQUEST);
        }
  }
  @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id){
        boolean delete = showtimeService.delete(id);
        if (delete){
            return new ResponseEntity<>("success", HttpStatus.OK);
        }else{
            return new ResponseEntity<>("fail", HttpStatus.BAD_REQUEST);
        }
  }

}
