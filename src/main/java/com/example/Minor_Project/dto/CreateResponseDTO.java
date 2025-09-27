package com.example.Minor_Project.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CreateResponseDTO {
    private Long id;
    private String errorCode;
    private String message;
}
