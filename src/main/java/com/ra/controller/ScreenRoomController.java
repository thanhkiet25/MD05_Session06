package com.ra.controller;

import com.ra.model.dto.ScreenRoomDTO;
import com.ra.model.entity.ScreenRoom;
import com.ra.service.ScreenRoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/screenrooms")
public class ScreenRoomController {
    @Autowired
    private ScreenRoomService screenRoomService;
    @GetMapping
        public ResponseEntity<List<ScreenRoom>> getAllScreenRoom(){
        return new ResponseEntity<>(screenRoomService.findAll(), HttpStatus.OK);
    }
    @PostMapping("/add")
    public ResponseEntity<?> addScreenRoom(@RequestBody ScreenRoomDTO screenRoomDTO){
        ScreenRoom newScreenRoom = screenRoomService.add(screenRoomDTO);
        if(newScreenRoom != null){
            return new ResponseEntity<> (newScreenRoom,HttpStatus.OK);
        }else{
            return new ResponseEntity<> ("add screenRoom failed",HttpStatus.BAD_REQUEST);
        }
    }
    @PutMapping("/edit/{id}")
    public ResponseEntity<?> editScreenRoom(@PathVariable Long id, @RequestBody ScreenRoomDTO screenRoomDTO){
        ScreenRoom update = screenRoomService.update(id, screenRoomDTO);
        if(update!=null){
            return new ResponseEntity<> (update,HttpStatus.OK);
        }else{
            return new ResponseEntity<> ("edit screenRoom failed",HttpStatus.BAD_REQUEST);
        }
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteScreenRoom(@PathVariable Long id){
        boolean delete = screenRoomService.deleteById(id);
        if(delete){
            return new ResponseEntity<> (HttpStatus.OK);
        }else{
            return new ResponseEntity<> ("delete screenRoom failed",HttpStatus.BAD_REQUEST);
        }
    }

}
