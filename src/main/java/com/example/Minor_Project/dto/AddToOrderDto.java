package com.example.Minor_Project.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class AddToOrderDto {
    private Long productId;
    private Integer quantity;
    private Long userId;
}
