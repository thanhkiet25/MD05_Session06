package com.ra.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.Internal;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class MovieDTO {
    private String title;
    private String description;
    private Integer duration;

}
