package com.ra.model.dto;

import com.ra.model.entity.Cinema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.expression.spel.CompilableIndexAccessor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class ScreenRoomDTO {
    private String name;
    private String capacity;
    private String type;
    private Cinema cinema;
}
