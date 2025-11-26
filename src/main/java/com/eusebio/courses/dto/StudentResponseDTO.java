package com.eusebio.courses.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class StudentResponseDTO {

    private String name;

    private String email;
}
