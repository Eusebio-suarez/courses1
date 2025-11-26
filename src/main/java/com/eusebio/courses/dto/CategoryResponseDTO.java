package com.eusebio.courses.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CategoryResponseDTO {

    private String name;

    private String description;
}
