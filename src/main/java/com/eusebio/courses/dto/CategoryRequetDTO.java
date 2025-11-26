package com.eusebio.courses.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CategoryRequetDTO {

    @NotBlank
    private String name;

    @NotBlank
    private String description;
}
