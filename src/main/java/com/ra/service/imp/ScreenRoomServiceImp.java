package com.ra.service.imp;

import com.ra.model.dto.ScreenRoomDTO;
import com.ra.model.entity.ScreenRoom;
import com.ra.repository.ScreenRoomRepository;
import com.ra.service.ScreenRoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScreenRoomServiceImp implements ScreenRoomService {
    @Autowired
    private ScreenRoomRepository screenRoomRepository;
    @Override
    public List<ScreenRoom> findAll() {
        return  screenRoomRepository.findAll();
    }

    @Override
    public ScreenRoom add(ScreenRoomDTO screenRoomDTO) {
        try{
            return screenRoomRepository.save(ConvertScreenRoomDTO(screenRoomDTO));
        }catch(Exception e){
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public ScreenRoom findById(Long id) {
        return screenRoomRepository.findById(id).orElseThrow(()-> new RuntimeException("ScreenRoom not found!"));
    }

    @Override
    public ScreenRoom update(Long id, ScreenRoomDTO screenRoomDTO) {
        ScreenRoom screenRoom = findById(id);
        if(screenRoom!=null){
            ScreenRoom newScreenRoom = ConvertScreenRoomDTO(screenRoomDTO);
            newScreenRoom.setId(id);
            try{
               return screenRoomRepository.save(newScreenRoom);
            }catch(Exception e){
                e.printStackTrace();
                return null;
            }
        }else{
            return null;
        }
    }

    @Override
    public boolean deleteById(Long id) {
        ScreenRoom screenRoom = findById(id);
        if(screenRoom!=null){
        try{
            screenRoomRepository.deleteById(id);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        }else {
            return false;
        }
    }
    public ScreenRoom ConvertScreenRoomDTO(ScreenRoomDTO screenRoomDTO) {
        return ScreenRoom
                .builder()
                .name(screenRoomDTO.getName())
                .capacity(screenRoomDTO.getCapacity())
                .cinema(screenRoomDTO.getCinema())
                .build();
    }
}
